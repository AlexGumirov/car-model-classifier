package ru.gumirov.carmodelclassifier.dto.carModel;

import io.swagger.v3.oas.annotations.media.*;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.*;

@Data
@Accessors(chain = true)
@Schema(description = "DTO запроса на создание или обновление модели автомобиля")
public class CarModelRequestDto {

    @NotBlank
    @Size(max = 255)
    @Schema(example = "Toyota Camry XV70", description = "Наименование модели автомобиля")
    private String name;

}
