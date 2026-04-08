package ru.gumirov.carmodelclassifier.dto.carModelClassification;

import io.swagger.v3.oas.annotations.media.*;
import lombok.*;
import lombok.experimental.*;
import ru.gumirov.carmodelclassifier.dto.carModel.*;

@Data
@Accessors(chain = true)
@Schema(description = "Модель автомобиля, которая не подошла")
public class CarModelClassificationRejectedCarModelDto {

    @Schema(description = "Модель автомобиля")
    private CarModelResponseDto carModel;

    @Schema(description = "Причины отклонения модели автомобиля")
    private CarModelClassificationRejectionReasonDto rejectionReason;

}
