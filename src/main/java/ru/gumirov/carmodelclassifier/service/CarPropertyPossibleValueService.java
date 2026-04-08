package ru.gumirov.carmodelclassifier.service;

import java.util.*;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.*;
import ru.gumirov.carmodelclassifier.dto.carPropertyPossibleValue.*;
import ru.gumirov.carmodelclassifier.entity.*;
import ru.gumirov.carmodelclassifier.enumeration.*;
import ru.gumirov.carmodelclassifier.mapper.*;
import ru.gumirov.carmodelclassifier.repository.*;
import ru.gumirov.carmodelclassifier.util.*;

@Service
@Transactional
@RequiredArgsConstructor
public class CarPropertyPossibleValueService {

    private final CarPropertyPossibleValueRepository carPropertyPossibleValueRepository;

    private final CarPropertyRepository carPropertyRepository;

    private final CarPropertyPossibleValueMapper carPropertyPossibleValueMapper;

    private final CodeGenerator codeGenerator;

    public CarPropertyPossibleValueResponseDto create(CarPropertyPossibleValueRequestDto dto) {
        validateDto(dto);

        CarPropertyEntity property = carPropertyRepository.findById(dto.getPropertyId())
            .orElseThrow(() -> new EntityNotFoundException(
                "Характеристика автомобиля не найдено: id=" + dto.getPropertyId()
            ));

        validateValueType(dto, property);

        CarPropertyPossibleValueEntity entity = carPropertyPossibleValueMapper.toEntity(dto);
        entity.setProperty(property);
        synchronizeCategoricalCode(entity, property, null);

        entity = carPropertyPossibleValueRepository.save(entity);
        return carPropertyPossibleValueMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public CarPropertyPossibleValueResponseDto findById(Long id) {
        CarPropertyPossibleValueEntity entity = carPropertyPossibleValueRepository.findById(
                id)
            .orElseThrow(() -> new EntityNotFoundException(
                "Возможное значение свойства не найдено: id=" + id
            ));

        return carPropertyPossibleValueMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public List<CarPropertyPossibleValueResponseDto> findAll() {
        return carPropertyPossibleValueRepository.findAllBy()
            .stream()
            .map(carPropertyPossibleValueMapper::toDto)
            .toList();
    }

    @Transactional(readOnly = true)
    public List<CarPropertyPossibleValueResponseDto> findAllByPropertyId(Long propertyId) {
        return carPropertyPossibleValueRepository.findAllByPropertyId(propertyId)
            .stream()
            .map(carPropertyPossibleValueMapper::toDto)
            .toList();
    }

    public CarPropertyPossibleValueResponseDto update(
        Long id,
        CarPropertyPossibleValueRequestDto dto
    ) {
        validateDto(dto);

        CarPropertyPossibleValueEntity entity = carPropertyPossibleValueRepository.findById(
                id)
            .orElseThrow(() -> new EntityNotFoundException(
                "Возможное значение свойства не найдено: id=" + id
            ));

        CarPropertyEntity property = carPropertyRepository.findById(dto.getPropertyId())
            .orElseThrow(() -> new EntityNotFoundException(
                "Характеристика автомобиля не найдено: id=" + dto.getPropertyId()
            ));

        validateValueType(dto, property);

        carPropertyPossibleValueMapper.update(entity, dto);
        entity.setProperty(property);
        synchronizeCategoricalCode(entity, property, id);

        entity = carPropertyPossibleValueRepository.save(entity);
        return carPropertyPossibleValueMapper.toDto(entity);
    }

    public void delete(Long id) {
        CarPropertyPossibleValueEntity entity = carPropertyPossibleValueRepository.findById(
                id)
            .orElseThrow(() -> new EntityNotFoundException(
                "Возможное значение свойства не найдено: id=" + id
            ));

        carPropertyPossibleValueRepository.delete(entity);
    }

    private void validateDto(CarPropertyPossibleValueRequestDto dto) {
        boolean hasNumeric =
            dto.getNumericMin() != null || dto.getNumericMax() != null;

        boolean hasCategorical = dto.getCategoricalName() != null;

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
        }

        if (hasCategorical) {
            if (isBlank(dto.getCategoricalName())) {
                throw new IllegalArgumentException(
                    "Для категориального значения необходимо заполнить categoricalName"
                );
            }
        }
    }

    private void validateValueType(
        CarPropertyPossibleValueRequestDto dto,
        CarPropertyEntity property
    ) {
        boolean hasNumeric = dto.getNumericMin() != null || dto.getNumericMax() != null;
        boolean hasCategorical = dto.getCategoricalName() != null && !dto.getCategoricalName()
            .isBlank();

        if (property.getValueType() == CarPropertyValueType.NUMERIC) {
            if (hasCategorical) {
                throw new IllegalArgumentException(
                    "Для свойства с типом NUMERIC нельзя задавать категориальное значение"
                );
            }
        }

        if (property.getValueType() == CarPropertyValueType.CATEGORICAL) {
            if (hasNumeric) {
                throw new IllegalArgumentException(
                    "Для свойства с типом CATEGORICAL нельзя задавать числовой диапазон"
                );
            }
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private void synchronizeCategoricalCode(
        CarPropertyPossibleValueEntity entity,
        CarPropertyEntity property,
        Long currentId
    ) {
        if (isBlank(entity.getCategoricalName())) {
            entity.setCategoricalCode(null);
            return;
        }

        String code = codeGenerator.generate(
            entity.getCategoricalName(),
            candidateCode -> currentId == null
                ? carPropertyPossibleValueRepository.existsByPropertyIdAndCategoricalCode(
                    property.getId(),
                    candidateCode
                )
                : carPropertyPossibleValueRepository.existsByPropertyIdAndCategoricalCodeAndIdNot(
                    property.getId(),
                    candidateCode,
                    currentId
                )
        );
        entity.setCategoricalCode(code);
    }

}
