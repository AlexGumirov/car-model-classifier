package ru.gumirov.carmodelclassifier.dto.carModelClassification;

import java.util.*;

import io.swagger.v3.oas.annotations.media.*;
import jakarta.validation.*;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.*;

@Data
@Accessors(chain = true)
@Schema(description = "DTO запроса на классификацию модели автомобиля")
public class CarModelClassificationRequestDto {

    @Valid
    @NotEmpty
    @Schema(description = "Список значений свойств для классификации")
    private List<CarModelClassificationPropertyValueDto> properties;

}
