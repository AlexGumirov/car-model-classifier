package ru.gumirov.carmodelclassifier.dto.carModelPropertyAssignment;

import io.swagger.v3.oas.annotations.media.*;
import lombok.*;
import lombok.experimental.*;
import ru.gumirov.carmodelclassifier.dto.carModelProperty.*;
import ru.gumirov.carmodelclassifier.dto.carPropertyPossibleValue.*;

@Data
@Accessors(chain = true)
@Schema(description = "DTO ответа со значением свойства модели автомобиля")
public class CarModelPropertyAssignmentResponseDto {

    @Schema(example = "1", description = "Идентификатор значения свойства модели автомобиля")
    private Long id;

    @Schema(description = "Связь модели автомобиля и свойства")
    private CarModelPropertyResponseDto carModelProperty;

    @Schema(example = "24", description = "Минимальное числовое значение")
    private Integer numericMin;

    @Schema(example = "28", description = "Максимальное числовое значение")
    private Integer numericMax;

    @Schema(description = "Категориальное значение свойства")
    private CarPropertyPossibleValueResponseDto categoricalValue;

}
