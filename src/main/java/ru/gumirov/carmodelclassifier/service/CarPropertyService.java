package ru.gumirov.carmodelclassifier.service;

import java.util.*;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.*;
import org.springframework.transaction.annotation.*;
import ru.gumirov.carmodelclassifier.dto.carProperty.*;
import ru.gumirov.carmodelclassifier.entity.*;
import ru.gumirov.carmodelclassifier.mapper.*;
import ru.gumirov.carmodelclassifier.repository.*;
import ru.gumirov.carmodelclassifier.util.*;

@Service
@Transactional
@RequiredArgsConstructor
public class CarPropertyService {

    private final CarPropertyRepository carPropertyRepository;

    private final CarPropertyMapper carPropertyMapper;

    private final CodeGenerator codeGenerator;

    public CarPropertyResponseDto create(CarPropertyRequestDto dto) {
        CarPropertyEntity entity = carPropertyMapper.toEntity(dto);
        entity.setCode(
            codeGenerator.generate(dto.getName(), carPropertyRepository::existsByCode)
        );
        entity = carPropertyRepository.save(entity);
        return carPropertyMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public CarPropertyResponseDto findById(Long id) {
        CarPropertyEntity entity = carPropertyRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Характеристика автомобиля не найдена: id=" + id));

        return carPropertyMapper.toDto(entity);
    }

    @Transactional(readOnly = true)
    public List<CarPropertyResponseDto> findAll() {
        return carPropertyRepository.findAll()
            .stream()
            .map(carPropertyMapper::toDto)
            .toList();
    }

    public CarPropertyResponseDto update(Long id, CarPropertyRequestDto dto) {
        CarPropertyEntity entity = carPropertyRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Характеристика автомобиля не найдена: id=" + id));

        carPropertyMapper.update(entity, dto);
        entity = carPropertyRepository.save(entity);

        return carPropertyMapper.toDto(entity);
    }

    public void delete(Long id) {
        CarPropertyEntity entity = carPropertyRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Характеристика автомобиля не найдена: id=" + id));

        carPropertyRepository.delete(entity);
    }

}
