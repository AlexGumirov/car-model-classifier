package ru.gumirov.carmodelclassifier.service;

import java.util.*;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.*;
import ru.gumirov.carmodelclassifier.dto.carModelPropertyAssignment.*;
import ru.gumirov.carmodelclassifier.entity.*;
import ru.gumirov.carmodelclassifier.enumeration.*;
import ru.gumirov.carmodelclassifier.mapper.*;
import ru.gumirov.carmodelclassifier.repository.*;

@Service
@Transactional
@RequiredArgsConstructor
public class CarModelPropertyAssignmentService {

    private final CarModelPropertyAssignmentRepository carModelPropertyAssignmentRepository;

    private final CarModelPropertyRepository carModelPropertyRepository;

    private final CarPropertyPossibleValueRepository carPropertyPossibleValueRepository;

    private final CarModelPropertyAssignmentMapper carModelPropertyAssignmentMapper;

    public CarModelPropertyAssignmentResponseDto create(CarModelPropertyAssignmentRequestDto dto) {
        CarModelPropertyEntity carModelProperty = carModelPropertyRepository.findById(
                dto.getCarModelPropertyId())
            .orElseThrow(() -> new EntityNotFoundException(
                "Связь модели автомобиля и свойства не найдена: id=" + dto.getCarModelPropertyId()
            ));

        CarPropertyPossibleValueEntity categoricalValue = resolveCategoricalValue(dto.getCategoricalValueId());

        validateAssignment(dto, carModelProperty, categoricalValue);
        validateDuplicate(dto, categoricalValue, null);

        CarModelPropertyAssignmentEntity entity = carModelPropertyAssignmentMapper.toEntity(dto);
        entity.setCarModelProperty(carModelProperty);
        entity.setCategoricalValue(categoricalValue);

        entity = carModelPropertyAssignmentRepository.save(entity);
        return carModelPropertyAssignmentMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public CarModelPropertyAssignmentResponseDto findById(Long id) {
        CarModelPropertyAssignmentEntity entity = carModelPropertyAssignmentRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException(
                "Значение свойства модели автомобиля не найдено: id=" + id
            ));

        return carModelPropertyAssignmentMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public List<CarModelPropertyAssignmentResponseDto> findAll() {
        return carModelPropertyAssignmentRepository.findAllBy()
            .stream()
            .map(carModelPropertyAssignmentMapper::toDto)
            .toList();
    }

    @Transactional(readOnly = true)
    public List<CarModelPropertyAssignmentResponseDto> findByCarModelPropertyId(Long carModelPropertyId) {
        return carModelPropertyAssignmentRepository.findAllByCarModelPropertyId(carModelPropertyId)
            .stream()
            .map(carModelPropertyAssignmentMapper::toDto)
            .toList();
    }

    @Transactional(readOnly = true)
    public List<CarModelPropertyAssignmentResponseDto> findAllByCarModelId(Long carModelId) {
        return carModelPropertyAssignmentRepository.findAllByCarModelPropertyCarModelId(carModelId)
            .stream()
            .map(carModelPropertyAssignmentMapper::toDto)
            .toList();
    }

    @Transactional(readOnly = true)
    public List<CarModelPropertyAssignmentResponseDto> findAllByPropertyId(Long propertyId) {
        return carModelPropertyAssignmentRepository.findAllByCarModelPropertyPropertyId(propertyId)
            .stream()
            .map(carModelPropertyAssignmentMapper::toDto)
            .toList();
    }

    public CarModelPropertyAssignmentResponseDto update(
        Long id,
        CarModelPropertyAssignmentRequestDto dto
    ) {
        CarModelPropertyAssignmentEntity entity = carModelPropertyAssignmentRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException(
                "Значение свойства модели автомобиля не найдено: id=" + id
            ));

        CarModelPropertyEntity carModelProperty = carModelPropertyRepository.findById(
                dto.getCarModelPropertyId())
            .orElseThrow(() -> new EntityNotFoundException(
                "Связь модели автомобиля и свойства не найдена: id=" + dto.getCarModelPropertyId()
            ));

        CarPropertyPossibleValueEntity categoricalValue = resolveCategoricalValue(dto.getCategoricalValueId());

        validateAssignment(dto, carModelProperty, categoricalValue);
        validateDuplicate(dto, categoricalValue, id);

        carModelPropertyAssignmentMapper.update(entity, dto);
        entity.setCarModelProperty(carModelProperty);
        entity.setCategoricalValue(categoricalValue);

        entity = carModelPropertyAssignmentRepository.save(entity);
        return carModelPropertyAssignmentMapper.toDto(entity);
    }

    public void delete(Long id) {
        CarModelPropertyAssignmentEntity entity = carModelPropertyAssignmentRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException(
                "Значение свойства модели автомобиля не найдено: id=" + id
            ));

        carModelPropertyAssignmentRepository.delete(entity);
    }

    private CarPropertyPossibleValueEntity resolveCategoricalValue(Long categoricalValueId) {
        if (categoricalValueId == null) {
            return null;
        }

        return carPropertyPossibleValueRepository.findById(categoricalValueId)
            .orElseThrow(() -> new EntityNotFoundException(
                "Возможное значение свойства не найдено: id=" + categoricalValueId
            ));
    }

    private void validateDuplicate(
        CarModelPropertyAssignmentRequestDto dto,
        CarPropertyPossibleValueEntity categoricalValue,
        Long currentId
    ) {
        carModelPropertyAssignmentRepository.findAllByCarModelPropertyId(dto.getCarModelPropertyId())
            .stream()
            .filter(existing -> !existing.getId().equals(currentId))
            .filter(existing -> isDuplicate(existing, dto, categoricalValue))
            .findFirst()
            .ifPresent(existing -> {
                throw new IllegalArgumentException(
                    "Такое значение для указанной связи модели автомобиля и свойства уже существует"
                );
            });
    }

    private boolean isDuplicate(
        CarModelPropertyAssignmentEntity existing,
        CarModelPropertyAssignmentRequestDto dto,
        CarPropertyPossibleValueEntity categoricalValue
    ) {
        if (dto.getCategoricalValueId() != null) {
            return existing.getCategoricalValue() != null
                   && existing.getCategoricalValue().getId().equals(categoricalValue.getId());
        }

        return equalsByValue(existing.getNumericMin(), dto.getNumericMin())
               && equalsByValue(existing.getNumericMax(), dto.getNumericMax());
    }

    private boolean equalsByValue(Integer left, Integer right) {
        if (left == null && right == null) {
            return true;
        }

        if (left == null || right == null) {
            return false;
        }

        return left.equals(right);
    }

    private void validateAssignment(
        CarModelPropertyAssignmentRequestDto dto,
        CarModelPropertyEntity carModelProperty,
        CarPropertyPossibleValueEntity categoricalValue
    ) {
        boolean hasNumeric = dto.getNumericMin() != null || dto.getNumericMax() != null;
        boolean hasCategorical = dto.getCategoricalValueId() != null;

        if (hasNumeric && hasCategorical) {
            throw new IllegalArgumentException(
                "Значение свойства не может одновременно быть числовым и категориальным"
            );
        }

        if (!hasNumeric && !hasCategorical) {
            throw new IllegalArgumentException(
                "Необходимо заполнить либо числовой диапазон, либо категориальное значение"
            );
        }

        CarPropertyEntity property = carModelProperty.getProperty();

        if (hasNumeric) {
            if (dto.getNumericMin() == null || dto.getNumericMax() == null) {
                throw new IllegalArgumentException(
                    "Для числового значения необходимо заполнить numericMin и numericMax"
                );
            }

            if (dto.getNumericMin().compareTo(dto.getNumericMax()) > 0) {
                throw new IllegalArgumentException(
                    "numericMin не может быть больше numericMax"
                );
            }

            if (property.getValueType() != CarPropertyValueType.NUMERIC) {
                throw new IllegalArgumentException(
                    "Числовой диапазон можно задавать только для свойства с типом NUMERIC"
                );
            }

            validateNumericRangeAgainstPossibleValues(
                property,
                dto.getNumericMin(),
                dto.getNumericMax()
            );
        }

        if (hasCategorical) {
            if (property.getValueType() != CarPropertyValueType.CATEGORICAL) {
                throw new IllegalArgumentException(
                    "Категориальное значение можно задавать только для свойства с типом CATEGORICAL"
                );
            }

            if (categoricalValue == null) {
                throw new IllegalArgumentException(
                    "Не найдено категориальное значение свойства"
                );
            }

            if (!categoricalValue.getProperty().getId().equals(property.getId())) {
                throw new IllegalArgumentException(
                    "Категориальное значение не принадлежит указанному свойству"
                );
            }
        }
    }

    private void validateNumericRangeAgainstPossibleValues(
        CarPropertyEntity property,
        Integer numericMin,
        Integer numericMax
    ) {
        List<CarPropertyPossibleValueEntity> possibleValues =
            carPropertyPossibleValueRepository.findAllByPropertyId(property.getId());

        List<CarPropertyPossibleValueEntity> numericPossibleValues = possibleValues.stream()
            .filter(value -> value.getNumericMin() != null && value.getNumericMax() != null)
            .toList();

        if (numericPossibleValues.isEmpty()) {
            throw new IllegalArgumentException(
                "Для числового свойства не заданы допустимые диапазоны значений"
            );
        }

        boolean fitsPossibleValues = numericPossibleValues.stream()
            .anyMatch(value -> isWithinRange(
                numericMin,
                numericMax,
                value.getNumericMin(),
                value.getNumericMax()
            ));

        if (!fitsPossibleValues) {
            throw new IllegalArgumentException(
                "Числовой диапазон модели автомобиля должен находиться в пределах допустимых значений свойства"
            );
        }
    }

    private boolean isWithinRange(
        Integer actualMin,
        Integer actualMax,
        Integer allowedMin,
        Integer allowedMax
    ) {
        return actualMin.compareTo(allowedMin) >= 0
               && actualMax.compareTo(allowedMax) <= 0;
    }

}
