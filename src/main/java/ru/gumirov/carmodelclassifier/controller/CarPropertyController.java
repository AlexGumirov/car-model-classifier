package ru.gumirov.carmodelclassifier.controller;

import java.util.*;

import io.swagger.v3.oas.annotations.tags.*;
import jakarta.validation.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.validation.annotation.*;
import org.springframework.web.bind.annotation.*;
import ru.gumirov.carmodelclassifier.dto.carProperty.*;
import ru.gumirov.carmodelclassifier.service.*;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/car-properties")
@Tag(name = "Car Properties", description = "Управление характеристиками автомобиля")
public class CarPropertyController {

    private final CarPropertyService carPropertyService;

    @PostMapping
    public CarPropertyResponseDto create(
        @Valid @RequestBody CarPropertyRequestDto dto
    ) {
        return carPropertyService.create(dto);
    }

    @GetMapping("/{id}")
    public CarPropertyResponseDto findById(
        @PathVariable @Positive Long id
    ) {
        return carPropertyService.findById(id);
    }

    @GetMapping
    public List<CarPropertyResponseDto> findAll() {
        return carPropertyService.findAll();
    }

    @PutMapping("/{id}")
    public CarPropertyResponseDto update(
        @PathVariable @Positive Long id,
        @Valid @RequestBody CarPropertyRequestDto dto
    ) {
        return carPropertyService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(
        @PathVariable @Positive Long id
    ) {
        carPropertyService.delete(id);
    }

}
