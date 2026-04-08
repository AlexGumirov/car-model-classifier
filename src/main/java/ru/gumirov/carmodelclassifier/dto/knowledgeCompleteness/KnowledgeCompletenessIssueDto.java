package ru.gumirov.carmodelclassifier.dto.knowledgeCompleteness;

import io.swagger.v3.oas.annotations.media.*;
import lombok.*;
import lombok.experimental.*;
import ru.gumirov.carmodelclassifier.dto.carModel.*;
import ru.gumirov.carmodelclassifier.dto.carProperty.*;

@Data
@Accessors(chain = true)
@Schema(description = "Проблема полноты базы знаний")
public class KnowledgeCompletenessIssueDto {

    @Schema(description = "Модель автомобиля")
    private CarModelResponseDto carModel;

    @Schema(description = "Свойство")
    private CarPropertyResponseDto property;

    @Schema(example = "ASSIGNMENT_MISSING", description = "Код проблемы")
    private String issueCode;

    @Schema(
        example = "Для модели автомобиля отсутствует значение свойства",
        description = "Описание проблемы"
    )
    private String message;

}
