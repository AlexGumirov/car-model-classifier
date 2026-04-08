package ru.gumirov.carmodelclassifier.service;

import java.util.*;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.*;
import ru.gumirov.carmodelclassifier.dto.carModelProperty.*;
import ru.gumirov.carmodelclassifier.entity.*;
import ru.gumirov.carmodelclassifier.mapper.*;
import ru.gumirov.carmodelclassifier.repository.*;

@Service
@Transactional
@RequiredArgsConstructor
public class CarModelPropertyService {

    private final CarModelPropertyRepository carModelPropertyRepository;

    private final CarModelRepository carModelRepository;

    private final CarPropertyRepository carPropertyRepository;

    private final CarModelPropertyMapper carModelPropertyMapper;

    public CarModelPropertyResponseDto create(CarModelPropertyRequestDto dto) {
        validateDuplicate(dto.getCarModelId(), dto.getPropertyId(), null);

        CarModelEntity carModel = carModelRepository.findById(dto.getCarModelId())
            .orElseThrow(() -> new EntityNotFoundException(
                "Климатический класс не найден: id=" + dto.getCarModelId()
            ));

        CarPropertyEntity property = carPropertyRepository.findById(dto.getPropertyId())
            .orElseThrow(() -> new EntityNotFoundException(
                "Характеристика автомобиля не найдено: id=" + dto.getPropertyId()
            ));

        CarModelPropertyEntity entity = carModelPropertyMapper.toEntity(dto);
        entity.setCarModel(carModel);
        entity.setProperty(property);

        entity = carModelPropertyRepository.save(entity);
        return carModelPropertyMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public CarModelPropertyResponseDto findById(Long id) {
        CarModelPropertyEntity entity = carModelPropertyRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException(
                "Связь модели автомобиля и свойства не найдена: id=" + id
            ));

        return carModelPropertyMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public List<CarModelPropertyResponseDto> findAll() {
        return carModelPropertyRepository.findAllBy()
            .stream()
            .map(carModelPropertyMapper::toDto)
            .toList();
    }

    @Transactional(readOnly = true)
    public List<CarModelPropertyResponseDto> findAllByCarModelId(Long carModelId) {
        return carModelPropertyRepository.findAllByCarModelId(carModelId)
            .stream()
            .map(carModelPropertyMapper::toDto)
            .toList();
    }

    @Transactional(readOnly = true)
    public List<CarModelPropertyResponseDto> findAllByPropertyId(Long propertyId) {
        return carModelPropertyRepository.findAllByPropertyId(propertyId)
            .stream()
            .map(carModelPropertyMapper::toDto)
            .toList();
    }

    public CarModelPropertyResponseDto update(Long id, CarModelPropertyRequestDto dto) {
        CarModelPropertyEntity entity = carModelPropertyRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException(
                "Связь модели автомобиля и свойства не найдена: id=" + id
            ));

        validateDuplicate(dto.getCarModelId(), dto.getPropertyId(), id);

        CarModelEntity carModel = carModelRepository.findById(dto.getCarModelId())
            .orElseThrow(() -> new EntityNotFoundException(
                "Климатический класс не найден: id=" + dto.getCarModelId()
            ));

        CarPropertyEntity property = carPropertyRepository.findById(dto.getPropertyId())
            .orElseThrow(() -> new EntityNotFoundException(
                "Характеристика автомобиля не найдено: id=" + dto.getPropertyId()
            ));

        carModelPropertyMapper.update(entity, dto);
        entity.setCarModel(carModel);
        entity.setProperty(property);

        entity = carModelPropertyRepository.save(entity);
        return carModelPropertyMapper.toDto(entity);
    }

    public void delete(Long id) {
        CarModelPropertyEntity entity = carModelPropertyRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException(
                "Связь модели автомобиля и свойства не найдена: id=" + id
            ));

        carModelPropertyRepository.delete(entity);
    }

    private void validateDuplicate(Long carModelId, Long propertyId, Long currentId) {
        carModelPropertyRepository.findByCarModelIdAndPropertyId(carModelId, propertyId)
            .ifPresent(existing -> {
                if (!existing.getId().equals(currentId)) {
                    throw new IllegalArgumentException(
                        "Связь модели автомобиля и свойства уже существует"
                    );
                }
            });
    }

}
