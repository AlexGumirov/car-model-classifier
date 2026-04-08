package ru.gumirov.carmodelclassifier.service;

import java.util.*;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.*;
import ru.gumirov.carmodelclassifier.dto.carModel.*;
import ru.gumirov.carmodelclassifier.entity.*;
import ru.gumirov.carmodelclassifier.mapper.*;
import ru.gumirov.carmodelclassifier.repository.*;
import ru.gumirov.carmodelclassifier.util.*;

@Service
@Transactional
@RequiredArgsConstructor
public class CarModelService {

    private final CarModelRepository carModelRepository;

    private final CarModelMapper carModelMapper;

    private final CodeGenerator codeGenerator;

    public CarModelResponseDto create(CarModelRequestDto dto) {
        CarModelEntity entity = carModelMapper.toEntity(dto);
        entity.setCode(
            codeGenerator.generate(dto.getName(), carModelRepository::existsByCode)
        );
        CarModelEntity saved = carModelRepository.save(entity);
        return carModelMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public CarModelResponseDto findById(Long id) {
        CarModelEntity entity = carModelRepository.findById(id)
            .orElseThrow(() ->
                new EntityNotFoundException("Климатический класс не найден: id=" + id)
            );

        return carModelMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public List<CarModelResponseDto> findAll() {
        return carModelRepository.findAll()
            .stream()
            .map(carModelMapper::toDto)
            .toList();
    }

    public CarModelResponseDto update(Long id, CarModelRequestDto dto) {
        CarModelEntity entity = carModelRepository.findById(id)
            .orElseThrow(() ->
                new EntityNotFoundException("Климатический класс не найден: id=" + id)
            );

        carModelMapper.update(entity, dto);
        entity = carModelRepository.save(entity);

        return carModelMapper.toDto(entity);
    }

    public void delete(Long id) {
        CarModelEntity entity = carModelRepository.findById(id)
            .orElseThrow(() ->
                new EntityNotFoundException("Климатический класс не найден: id=" + id)
            );

        carModelRepository.delete(entity);
    }

}
