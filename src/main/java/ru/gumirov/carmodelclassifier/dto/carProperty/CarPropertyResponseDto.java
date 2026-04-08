package ru.gumirov.carmodelclassifier.dto.carProperty;

import io.swagger.v3.oas.annotations.media.*;
import lombok.*;
import lombok.experimental.*;
import ru.gumirov.carmodelclassifier.enumeration.*;

@Data
@Accessors(chain = true)
@Schema(description = "DTO ответа с характеристикой автомобиля")
public class CarPropertyResponseDto {

    @Schema(example = "1", description = "Идентификатор свойства")
    private Long id;

    @Schema(example = "ENGINE_POWER_HP", description = "Код свойства")
    private String code;

    @Schema(example = "Мощность двигателя", description = "Наименование свойства")
    private String name;

    @Schema(example = "NUMERIC", description = "Тип значения свойства")
    private CarPropertyValueType valueType;

}
