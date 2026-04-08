package ru.gumirov.carmodelclassifier.dto.carModelClassification;

import io.swagger.v3.oas.annotations.media.*;
import lombok.*;
import lombok.experimental.*;

@Data
@Accessors(chain = true)
@Schema(description = "Причина отклонения модели автомобиля")
public class CarModelClassificationRejectionReasonDto {

    @Schema(example = "Мощность двигателя", description = "Наименование свойства")
    private String propertyName;

    @Schema(example = "249", description = "Фактическое значение")
    private String actualValue;

    @Schema(example = "[200; 250]", description = "Ожидаемое значение")
    private String expectedValue;

    @Schema(
        example = "Значение свойства не входит в допустимый диапазон",
        description = "Причина отклонения"
    )
    private String reason;

}
