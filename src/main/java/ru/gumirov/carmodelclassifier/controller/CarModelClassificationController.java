package ru.gumirov.carmodelclassifier.controller;

import io.swagger.v3.oas.annotations.tags.*;
import jakarta.validation.*;
import lombok.*;
import org.springframework.validation.annotation.*;
import org.springframework.web.bind.annotation.*;
import ru.gumirov.carmodelclassifier.dto.carModelClassification.*;
import ru.gumirov.carmodelclassifier.service.*;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/car-model-classification")
@Tag(
    name = "Car Model Classification",
    description = "Классификация модели автомобиля по значениям характеристик"
)
public class CarModelClassificationController {

    private final CarModelClassificationService carModelClassificationService;

    @PostMapping("/classify")
    public CarModelClassificationResponseDto classify(
        @Valid @RequestBody CarModelClassificationRequestDto dto
    ) {
        return carModelClassificationService.classify(dto);
    }

}
