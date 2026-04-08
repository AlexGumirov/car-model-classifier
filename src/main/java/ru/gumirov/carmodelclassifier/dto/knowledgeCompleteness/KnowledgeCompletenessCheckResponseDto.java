package ru.gumirov.carmodelclassifier.dto.knowledgeCompleteness;

import java.util.*;

import io.swagger.v3.oas.annotations.media.*;
import lombok.*;
import lombok.experimental.*;

@Data
@Accessors(chain = true)
@Schema(description = "Результат проверки полноты базы знаний")
public class KnowledgeCompletenessCheckResponseDto {

    @Schema(example = "false", description = "Полна ли база знаний")
    private boolean complete;

    @Schema(example = "3", description = "Количество найденных проблем")
    private int issuesCount;

    @Schema(description = "Список найденных проблем")
    private List<KnowledgeCompletenessIssueDto> issues;

}
