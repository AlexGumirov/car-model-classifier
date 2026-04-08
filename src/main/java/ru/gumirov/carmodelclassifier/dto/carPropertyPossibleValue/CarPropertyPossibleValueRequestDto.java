package ru.gumirov.carmodelclassifier.dto.carPropertyPossibleValue;

import io.swagger.v3.oas.annotations.media.*;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.*;

@Data
@Accessors(chain = true)
@Schema(description = "DTO запроса на создание или обновление возможного значения характеристики автомобиля")
public class CarPropertyPossibleValueRequestDto {

    @NotNull
    @Positive
    @Schema(example = "1", description = "Идентификатор свойства")
    private Long propertyId;

    @Schema(example = "-60", description = "Минимальное числовое значение")
    private Integer numericMin;

    @Schema(example = "35", description = "Максимальное числовое значение")
    private Integer numericMax;

    @Size(max = 255)
    @Schema(example = "Седан", description = "Наименование категориального значения")
    private String categoricalName;

}
