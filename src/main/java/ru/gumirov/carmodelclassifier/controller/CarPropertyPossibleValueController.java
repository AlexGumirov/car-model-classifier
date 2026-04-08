package ru.gumirov.carmodelclassifier.controller;

import java.util.*;

import io.swagger.v3.oas.annotations.tags.*;
import jakarta.validation.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.validation.annotation.*;
import org.springframework.web.bind.annotation.*;
import ru.gumirov.carmodelclassifier.dto.carPropertyPossibleValue.*;
import ru.gumirov.carmodelclassifier.service.*;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/car-property-possible-values")
@Tag(
    name = "Car Property Possible Values",
    description = "Управление возможными значениями характеристик автомобиля"
)
public class CarPropertyPossibleValueController {

    private final CarPropertyPossibleValueService carPropertyPossibleValueService;

    @PostMapping
    public CarPropertyPossibleValueResponseDto create(
        @Valid @RequestBody CarPropertyPossibleValueRequestDto dto
    ) {
        return carPropertyPossibleValueService.create(dto);
    }

    @GetMapping("/{id}")
    public CarPropertyPossibleValueResponseDto findById(
        @PathVariable @Positive Long id
    ) {
        return carPropertyPossibleValueService.findById(id);
    }

    @GetMapping
    public List<CarPropertyPossibleValueResponseDto> findAll() {
        return carPropertyPossibleValueService.findAll();
    }

    @GetMapping("/by-property/{propertyId}")
    public List<CarPropertyPossibleValueResponseDto> findAllByPropertyId(
        @PathVariable @Positive Long propertyId
    ) {
        return carPropertyPossibleValueService.findAllByPropertyId(propertyId);
    }

    @PutMapping("/{id}")
    public CarPropertyPossibleValueResponseDto update(
        @PathVariable @Positive Long id,
        @Valid @RequestBody CarPropertyPossibleValueRequestDto dto
    ) {
        return carPropertyPossibleValueService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(
        @PathVariable @Positive Long id
    ) {
        carPropertyPossibleValueService.delete(id);
    }

}
