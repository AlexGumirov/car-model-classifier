package ru.gumirov.carmodelclassifier.dto.carModelProperty;

import io.swagger.v3.oas.annotations.media.*;
import lombok.*;
import lombok.experimental.*;
import ru.gumirov.carmodelclassifier.dto.carModel.*;
import ru.gumirov.carmodelclassifier.dto.carProperty.*;

@Data
@Accessors(chain = true)
@Schema(description = "DTO ответа со связью модели автомобиля и свойства")
public class CarModelPropertyResponseDto {

    @Schema(example = "1", description = "Идентификатор связи")
    private Long id;

    @Schema(description = "Модель автомобиля")
    private CarModelResponseDto carModel;

    @Schema(description = "Характеристика автомобиля")
    private CarPropertyResponseDto property;

}
