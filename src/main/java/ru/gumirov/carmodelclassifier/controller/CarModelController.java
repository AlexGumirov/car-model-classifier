package ru.gumirov.carmodelclassifier.controller;

import java.util.*;

import io.swagger.v3.oas.annotations.tags.*;
import jakarta.validation.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.validation.annotation.*;
import org.springframework.web.bind.annotation.*;
import ru.gumirov.carmodelclassifier.dto.carModel.*;
import ru.gumirov.carmodelclassifier.service.*;

@Validated
@RestController
@RequestMapping("/api/car-models")
@RequiredArgsConstructor
@Tag(name = "Car Models", description = "Управление моделями автомобилей")
public class CarModelController {

    private final CarModelService carModelService;

    @PostMapping
    public CarModelResponseDto create(
        @Valid @RequestBody CarModelRequestDto dto
    ) {
        return carModelService.create(dto);
    }

    @GetMapping("/{id}")
    public CarModelResponseDto findById(
        @PathVariable @Positive Long id
    ) {
        return carModelService.findById(id);
    }

    @GetMapping
    public List<CarModelResponseDto> findAll() {
        return carModelService.findAll();
    }

    @PutMapping("/{id}")
    public CarModelResponseDto update(
        @PathVariable @Positive Long id,
        @Valid @RequestBody CarModelRequestDto dto
    ) {
        return carModelService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(
        @PathVariable @Positive Long id
    ) {
        carModelService.delete(id);
    }

}
