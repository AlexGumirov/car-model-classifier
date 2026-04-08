package ru.gumirov.carmodelclassifier.service;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.*;
import ru.gumirov.carmodelclassifier.dto.carModel.*;
import ru.gumirov.carmodelclassifier.dto.carModelClassification.*;
import ru.gumirov.carmodelclassifier.entity.*;
import ru.gumirov.carmodelclassifier.enumeration.*;
import ru.gumirov.carmodelclassifier.mapper.*;
import ru.gumirov.carmodelclassifier.repository.*;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CarModelClassificationService {

    private final CarModelPropertyAssignmentRepository assignmentRepository;

    private final CarModelRepository carModelRepository;

    private final CarPropertyRepository carPropertyRepository;

    private final CarPropertyPossibleValueRepository carPropertyPossibleValueRepository;

    private final CarModelMapper carModelMapper;

    private final CarModelClassificationMapper carModelClassificationMapper;

    public CarModelClassificationResponseDto classify(CarModelClassificationRequestDto dto) {
        Map<String, CarPropertyEntity> propertiesByCode = validateRequest(dto);

        Map<String, CarModelClassificationPropertyValueDto> actualValues = dto.getProperties()
            .stream()
            .collect(Collectors.toMap(
                CarModelClassificationPropertyValueDto::getPropertyCode,
                Function.identity(),
                (first, second) -> second,
                LinkedHashMap::new
            ));

        List<CarModelPropertyAssignmentEntity> assignments = assignmentRepository.findAllBy();

        Map<CarModelEntity, List<CarModelPropertyAssignmentEntity>> groupedAssignments = assignments.stream()
            .collect(Collectors.groupingBy(
                assignment -> assignment.getCarModelProperty().getCarModel()
            ));

        List<CarModelEntity> carModels = carModelRepository.findAll()
            .stream()
            .sorted(Comparator.comparing(CarModelEntity::getId))
            .toList();

        List<CarModelResponseDto> matchedCarModels = new ArrayList<>();
        List<CarModelClassificationRejectedCarModelDto> rejectedCarModels = new ArrayList<>();

        for (CarModelEntity carModel : carModels) {
            List<CarModelPropertyAssignmentEntity> carModelAssignments =
                groupedAssignments.getOrDefault(carModel, List.of());
            CarModelClassificationRejectionReasonDto rejectionReason =
                findRejectionReason(
                    actualValues,
                    propertiesByCode,
                    carModelAssignments
                );

            if (rejectionReason == null) {
                matchedCarModels.add(carModelMapper.toDto(carModel));
            } else {
                rejectedCarModels.add(
                    carModelClassificationMapper.toRejectedCarModel(
                        carModel,
                        rejectionReason
                    )
                );
            }
        }

        if (matchedCarModels.isEmpty()) {
            throw new EntityNotFoundException("Подходящие модели автомобилей не найдены");
        }

        return carModelClassificationMapper.toResponse(
            matchedCarModels,
            rejectedCarModels
        );
    }

    private CarModelClassificationRejectionReasonDto findRejectionReason(
        Map<String, CarModelClassificationPropertyValueDto> actualValues,
        Map<String, CarPropertyEntity> propertiesByCode,
        List<CarModelPropertyAssignmentEntity> assignments
    ) {
        Map<String, List<CarModelPropertyAssignmentEntity>> assignmentsByPropertyCode =
            assignments.stream()
                .collect(Collectors.groupingBy(
                    assignment -> assignment.getCarModelProperty().getProperty().getCode()
                ));

        for (Map.Entry<String, CarModelClassificationPropertyValueDto> requestEntry : actualValues.entrySet()) {
            String propertyCode = requestEntry.getKey();
            CarPropertyEntity property = propertiesByCode.get(propertyCode);
            List<CarModelPropertyAssignmentEntity> propertyAssignments =
                assignmentsByPropertyCode.getOrDefault(propertyCode, List.of());

            if (propertyAssignments.isEmpty()) {
                return new CarModelClassificationRejectionReasonDto()
                    .setPropertyName(property.getName())
                    .setActualValue(null)
                    .setExpectedValue(null)
                    .setReason("Для свойства не задано значение для модели автомобиля");
            }

            CarModelClassificationRejectionReasonDto reason =
                checkPropertyGroup(requestEntry.getValue(), propertyAssignments, property);

            if (reason != null) {
                return reason;
            }
        }

        return null;
    }

    private CarModelClassificationRejectionReasonDto checkPropertyGroup(
        CarModelClassificationPropertyValueDto actualValue,
        List<CarModelPropertyAssignmentEntity> assignments,
        CarPropertyEntity property
    ) {
        if (property.getValueType() == CarPropertyValueType.NUMERIC) {
            return checkNumericPropertyGroup(actualValue, assignments, property);
        }

        if (property.getValueType() == CarPropertyValueType.CATEGORICAL) {
            return checkCategoricalPropertyGroup(actualValue, assignments, property);
        }

        return new CarModelClassificationRejectionReasonDto()
            .setPropertyName(property.getName())
            .setReason("Неизвестный тип свойства");
    }

    private CarModelClassificationRejectionReasonDto checkNumericPropertyGroup(
        CarModelClassificationPropertyValueDto actualValue,
        List<CarModelPropertyAssignmentEntity> assignments,
        CarPropertyEntity property
    ) {
        if (actualValue == null || actualValue.getNumericValue() == null) {
            return null;
        }

        Integer actualNumericValue = actualValue.getNumericValue();
        List<CarModelPropertyAssignmentEntity> validAssignments = assignments.stream()
            .filter(assignment -> assignment.getNumericMin() != null && assignment.getNumericMax() != null)
            .toList();

        if (validAssignments.isEmpty()) {
            return new CarModelClassificationRejectionReasonDto()
                .setPropertyName(property.getName())
                .setActualValue(actualNumericValue.toString())
                .setExpectedValue(null)
                .setReason("Для свойства не задан допустимый числовой диапазон");
        }

        boolean matches = validAssignments.stream().anyMatch(assignment ->
            actualNumericValue.compareTo(assignment.getNumericMin()) >= 0
            && actualNumericValue.compareTo(assignment.getNumericMax()) <= 0
        );

        if (matches) {
            return null;
        }

        String expectedValue = validAssignments.stream()
            .map(assignment -> rangeToString(assignment.getNumericMin(), assignment.getNumericMax()))
            .distinct()
            .collect(Collectors.joining(", "));

        return new CarModelClassificationRejectionReasonDto()
            .setPropertyName(property.getName())
            .setActualValue(actualNumericValue.toString())
            .setExpectedValue(expectedValue)
            .setReason("Значение свойства не входит в допустимый диапазон");
    }

    private CarModelClassificationRejectionReasonDto checkCategoricalPropertyGroup(
        CarModelClassificationPropertyValueDto actualValue,
        List<CarModelPropertyAssignmentEntity> assignments,
        CarPropertyEntity property
    ) {
        String actualCategoricalCode = actualValue != null
            ? actualValue.getCategoricalValueCode()
            : null;

        if (actualCategoricalCode == null || actualCategoricalCode.isBlank()) {
            return null;
        }

        List<String> expectedNames = assignments.stream()
            .map(CarModelPropertyAssignmentEntity::getCategoricalValue)
            .filter(Objects::nonNull)
            .map(CarPropertyPossibleValueEntity::getCategoricalName)
            .filter(Objects::nonNull)
            .filter(name -> !name.isBlank())
            .distinct()
            .toList();

        String actualCategoricalName = resolveCategoricalName(property.getId(), actualCategoricalCode);

        if (expectedNames.isEmpty()) {
            return new CarModelClassificationRejectionReasonDto()
                .setPropertyName(property.getName())
                .setActualValue(actualCategoricalName)
                .setExpectedValue(null)
                .setReason("Для свойства не задано допустимое категориальное значение");
        }

        boolean matches = assignments.stream()
            .map(CarModelPropertyAssignmentEntity::getCategoricalValue)
            .filter(Objects::nonNull)
            .map(CarPropertyPossibleValueEntity::getCategoricalCode)
            .filter(Objects::nonNull)
            .anyMatch(expectedCategoricalCode -> expectedCategoricalCode.equalsIgnoreCase(actualCategoricalCode));
        if (matches) {
            return null;
        }

        return new CarModelClassificationRejectionReasonDto()
            .setPropertyName(property.getName())
            .setActualValue(actualCategoricalName)
            .setExpectedValue(String.join(", ", expectedNames))
            .setReason("Категориальное значение свойства не совпадает");
    }

    private String resolveCategoricalName(Long propertyId, String categoricalCode) {
        return carPropertyPossibleValueRepository.findByPropertyIdAndCategoricalCodeIgnoreCase(
                propertyId,
                categoricalCode
            )
            .map(CarPropertyPossibleValueEntity::getCategoricalName)
            .filter(name -> !name.isBlank())
            .orElse(categoricalCode);
    }

    private Map<String, CarPropertyEntity> validateRequest(CarModelClassificationRequestDto dto) {
        if (dto == null || dto.getProperties() == null || dto.getProperties().isEmpty()) {
            throw new IllegalArgumentException(
                "Список свойств для классификации не должен быть пустым"
            );
        }

        for (CarModelClassificationPropertyValueDto propertyValueDto : dto.getProperties()) {
            if (propertyValueDto.getPropertyCode() == null || propertyValueDto.getPropertyCode()
                .isBlank()) {
                throw new IllegalArgumentException("Код свойства не должен быть пустым");
            }

            boolean hasNumericValue = propertyValueDto.getNumericValue() != null;
            boolean hasCategoricalValue = propertyValueDto.getCategoricalValueCode() != null
                                          && !propertyValueDto.getCategoricalValueCode().isBlank();

            if (hasNumericValue && hasCategoricalValue) {
                throw new IllegalArgumentException(
                    "Свойство '" + propertyValueDto.getPropertyCode()
                    + "' не может одновременно содержать numericValue и categoricalValueCode"
                );
            }

            if (!hasNumericValue && !hasCategoricalValue) {
                throw new IllegalArgumentException(
                    "Свойство '" + propertyValueDto.getPropertyCode()
                    + "' должно содержать либо numericValue, либо categoricalValueCode"
                );
            }
        }

        long distinctCount = dto.getProperties().stream()
            .map(CarModelClassificationPropertyValueDto::getPropertyCode)
            .distinct()
            .count();

        if (distinctCount != dto.getProperties().size()) {
            throw new IllegalArgumentException("Коды свойств в запросе должны быть уникальными");
        }

        Set<String> requestedCodes = dto.getProperties().stream()
            .map(CarModelClassificationPropertyValueDto::getPropertyCode)
            .collect(Collectors.toCollection(LinkedHashSet::new));

        Map<String, CarPropertyEntity> propertiesByCode = carPropertyRepository.findAllByCodeIn(
                requestedCodes)
            .stream()
            .collect(Collectors.toMap(
                CarPropertyEntity::getCode,
                Function.identity()
            ));

        List<String> unknownCodes = requestedCodes.stream()
            .filter(code -> !propertiesByCode.containsKey(code))
            .toList();

        if (!unknownCodes.isEmpty()) {
            throw new IllegalArgumentException(
                "Неизвестные коды свойств: " + String.join(", ", unknownCodes)
            );
        }

        for (CarModelClassificationPropertyValueDto propertyValueDto : dto.getProperties()) {
            CarPropertyEntity property = propertiesByCode.get(propertyValueDto.getPropertyCode());
            validatePropertyValueType(propertyValueDto, property);
        }

        return propertiesByCode;
    }

    private void validatePropertyValueType(
        CarModelClassificationPropertyValueDto propertyValueDto,
        CarPropertyEntity property
    ) {
        boolean hasNumericValue = propertyValueDto.getNumericValue() != null;
        boolean hasCategoricalValue = propertyValueDto.getCategoricalValueCode() != null
                                      && !propertyValueDto.getCategoricalValueCode().isBlank();

        if (property.getValueType() == CarPropertyValueType.NUMERIC && !hasNumericValue) {
            throw new IllegalArgumentException(
                "Свойство '" + property.getCode() + "' должно содержать numericValue"
            );
        }

        if (property.getValueType() == CarPropertyValueType.CATEGORICAL && !hasCategoricalValue) {
            throw new IllegalArgumentException(
                "Свойство '" + property.getCode() + "' должно содержать categoricalValueCode"
            );
        }
    }

    private String rangeToString(Integer min, Integer max) {
        if (min == null || max == null) {
            return null;
        }

        return "[" + min + "; " + max + "]";
    }

}
