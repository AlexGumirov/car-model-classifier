package ru.gumirov.carmodelclassifier.dto.carModelPropertyAssignment;

import io.swagger.v3.oas.annotations.media.*;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.*;

@Data
@Accessors(chain = true)
@Schema(description = "DTO запроса на создание или обновление значения свойства модели автомобиля")
public class CarModelPropertyAssignmentRequestDto {

    @NotNull
    @Positive
    @Schema(example = "1", description = "Идентификатор связи модели автомобиля и свойства")
    private Long carModelPropertyId;

    @Schema(example = "24", description = "Минимальное числовое значение")
    private Integer numericMin;

    @Schema(example = "28", description = "Максимальное числовое значение")
    private Integer numericMax;

    @Positive
    @Schema(example = "10", description = "Идентификатор категориального значения")
    private Long categoricalValueId;

}
