package ru.gumirov.carmodelclassifier.dto.carModelClassification;

import java.util.*;

import io.swagger.v3.oas.annotations.media.*;
import lombok.*;
import lombok.experimental.*;
import ru.gumirov.carmodelclassifier.dto.carModel.*;

@Data
@Accessors(chain = true)
@Schema(description = "DTO ответа классификации модели автомобиля")
public class CarModelClassificationResponseDto {

    @Schema(description = "Подходящие модели автомобилей")
    private List<CarModelResponseDto> matchedCarModels;

    @Schema(description = "Список моделей автомобилей, которые не подошли")
    private List<CarModelClassificationRejectedCarModelDto> rejectedCarModels;

}
