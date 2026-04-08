package ru.gumirov.carmodelclassifier.dto.carProperty;

import io.swagger.v3.oas.annotations.media.*;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.*;
import ru.gumirov.carmodelclassifier.enumeration.*;

@Data
@Accessors(chain = true)
@Schema(description = "DTO запроса на создание или обновление характеристики автомобиля")
public class CarPropertyRequestDto {

    @NotBlank
    @Size(max = 255)
    @Schema(example = "Мощность двигателя", description = "Наименование свойства")
    private String name;

    @NotNull
    @Schema(
        example = "NUMERIC",
        description = "Тип значения свойства",
        allowableValues = {"NUMERIC", "CATEGORICAL"}
    )
    private CarPropertyValueType valueType;

}
