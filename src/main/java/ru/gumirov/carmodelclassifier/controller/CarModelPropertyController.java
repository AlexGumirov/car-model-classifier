package ru.gumirov.carmodelclassifier.controller;

import java.util.*;

import io.swagger.v3.oas.annotations.tags.*;
import jakarta.validation.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.validation.annotation.*;
import org.springframework.web.bind.annotation.*;
import ru.gumirov.carmodelclassifier.dto.carModelProperty.*;
import ru.gumirov.carmodelclassifier.service.*;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/car-model-properties")
@Tag(
    name = "Car Model Properties",
    description = "Управление связями моделей автомобилей и свойств"
)
public class CarModelPropertyController {

    private final CarModelPropertyService carModelPropertyService;

    @PostMapping
    public CarModelPropertyResponseDto create(
        @Valid @RequestBody CarModelPropertyRequestDto dto
    ) {
        return carModelPropertyService.create(dto);
    }

    @GetMapping("/{id}")
    public CarModelPropertyResponseDto findById(
        @PathVariable @Positive Long id
    ) {
        return carModelPropertyService.findById(id);
    }

    @GetMapping
    public List<CarModelPropertyResponseDto> findAll() {
        return carModelPropertyService.findAll();
    }

    @GetMapping("/by-car-model/{carModelId}")
    public List<CarModelPropertyResponseDto> findAllByCarModelId(
        @PathVariable @Positive Long carModelId
    ) {
        return carModelPropertyService.findAllByCarModelId(carModelId);
    }

    @GetMapping("/by-property/{propertyId}")
    public List<CarModelPropertyResponseDto> findAllByPropertyId(
        @PathVariable @Positive Long propertyId
    ) {
        return carModelPropertyService.findAllByPropertyId(propertyId);
    }

    @PutMapping("/{id}")
    public CarModelPropertyResponseDto update(
        @PathVariable @Positive Long id,
        @Valid @RequestBody CarModelPropertyRequestDto dto
    ) {
        return carModelPropertyService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(
        @PathVariable @Positive Long id
    ) {
        carModelPropertyService.delete(id);
    }

}
