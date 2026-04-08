package ru.gumirov.carmodelclassifier.dto.carModelClassification;

import io.swagger.v3.oas.annotations.media.*;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.*;

@Data
@Accessors(chain = true)
@Schema(description = "Значение свойства для классификации")
public class CarModelClassificationPropertyValueDto {

    @Size(max = 100)
    @Schema(example = "ENGINE_POWER_HP", description = "Код свойства")
    private String propertyCode;

    @Schema(example = "249", description = "Числовое значение свойства")
    private Integer numericValue;

    @Size(max = 100)
    @Schema(example = "SEDAN", description = "Код категориального значения свойства")
    private String categoricalValueCode;

}
