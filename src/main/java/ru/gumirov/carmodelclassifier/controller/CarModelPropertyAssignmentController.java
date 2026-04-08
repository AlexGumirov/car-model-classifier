package ru.gumirov.carmodelclassifier.controller;

import java.util.*;

import io.swagger.v3.oas.annotations.tags.*;
import jakarta.validation.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.validation.annotation.*;
import org.springframework.web.bind.annotation.*;
import ru.gumirov.carmodelclassifier.dto.carModelPropertyAssignment.*;
import ru.gumirov.carmodelclassifier.service.*;

@RestController
@Validated
@RequiredArgsConstructor
@RequestMapping("/api/car-model-property-assignments")
@Tag(
    name = "Car Model Property Assignments",
    description = "Управление значениями свойств моделей автомобилей"
)
public class CarModelPropertyAssignmentController {

    private final CarModelPropertyAssignmentService carModelPropertyAssignmentService;

    @PostMapping
    public CarModelPropertyAssignmentResponseDto create(
        @Valid @RequestBody CarModelPropertyAssignmentRequestDto dto
    ) {
        return carModelPropertyAssignmentService.create(dto);
    }

    @GetMapping("/{id}")
    public CarModelPropertyAssignmentResponseDto findById(
        @PathVariable @Positive Long id
    ) {
        return carModelPropertyAssignmentService.findById(id);
    }

    @GetMapping
    public List<CarModelPropertyAssignmentResponseDto> findAll() {
        return carModelPropertyAssignmentService.findAll();
    }

    @GetMapping("/by-car-model-property/{carModelPropertyId}")
    public List<CarModelPropertyAssignmentResponseDto> findByCarModelPropertyId(
        @PathVariable @Positive Long carModelPropertyId
    ) {
        return carModelPropertyAssignmentService.findByCarModelPropertyId(carModelPropertyId);
    }

    @GetMapping("/by-car-model/{carModelId}")
    public List<CarModelPropertyAssignmentResponseDto> findAllByCarModelId(
        @PathVariable @Positive Long carModelId
    ) {
        return carModelPropertyAssignmentService.findAllByCarModelId(carModelId);
    }

    @GetMapping("/by-property/{propertyId}")
    public List<CarModelPropertyAssignmentResponseDto> findAllByPropertyId(
        @PathVariable @Positive Long propertyId
    ) {
        return carModelPropertyAssignmentService.findAllByPropertyId(propertyId);
    }

    @PutMapping("/{id}")
    public CarModelPropertyAssignmentResponseDto update(
        @PathVariable @Positive Long id,
        @Valid @RequestBody CarModelPropertyAssignmentRequestDto dto
    ) {
        return carModelPropertyAssignmentService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(
        @PathVariable @Positive Long id
    ) {
        carModelPropertyAssignmentService.delete(id);
    }

}
