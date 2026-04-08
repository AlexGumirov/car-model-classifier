package ru.gumirov.carmodelclassifier.dto.carModel;

import io.swagger.v3.oas.annotations.media.*;
import lombok.*;
import lombok.experimental.*;

@Data
@Accessors(chain = true)
@Schema(description = "DTO ответа с моделью автомобиля")
public class CarModelResponseDto {

    @Schema(example = "1", description = "Идентификатор модели автомобиля")
    private Long id;

    @Schema(example = "CAMRY_XV70", description = "Код модели автомобиля")
    private String code;

    @Schema(example = "Toyota Camry XV70", description = "Наименование модели автомобиля")
    private String name;

}
