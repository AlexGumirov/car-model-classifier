package ru.gumirov.carmodelclassifier.dto.carModelProperty;

import io.swagger.v3.oas.annotations.media.*;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.*;

@Data
@Accessors(chain = true)
@Schema(description = "DTO запроса на создание или обновление связи модели автомобиля и свойства")
public class CarModelPropertyRequestDto {

    @NotNull
    @Positive
    @Schema(example = "1", description = "Идентификатор модели автомобиля")
    private Long carModelId;

    @NotNull
    @Positive
    @Schema(example = "1", description = "Идентификатор свойства")
    private Long propertyId;

}
