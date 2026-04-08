package ru.gumirov.carmodelclassifier.dto.carPropertyPossibleValue;

import io.swagger.v3.oas.annotations.media.*;
import lombok.*;
import lombok.experimental.*;
import ru.gumirov.carmodelclassifier.dto.carProperty.*;

@Data
@Accessors(chain = true)
@Schema(description = "DTO ответа с возможным значением характеристики автомобиля")
public class CarPropertyPossibleValueResponseDto {

    @Schema(example = "1", description = "Идентификатор возможного значения")
    private Long id;

    @Schema(description = "Характеристика автомобиля")
    private CarPropertyResponseDto property;

    @Schema(example = "-60", description = "Минимальное числовое значение")
    private Integer numericMin;

    @Schema(example = "35", description = "Максимальное числовое значение")
    private Integer numericMax;

    @Schema(example = "SEDAN", description = "Код категориального значения")
    private String categoricalCode;

    @Schema(example = "Седан", description = "Наименование категориального значения")
    private String categoricalName;

}
