package ru.gumirov.carmodelclassifier.controller;

import io.swagger.v3.oas.annotations.tags.*;
import lombok.*;
import org.springframework.validation.annotation.*;
import org.springframework.web.bind.annotation.*;
import ru.gumirov.carmodelclassifier.dto.knowledgeCompleteness.*;
import ru.gumirov.carmodelclassifier.service.*;

@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/knowledge")
@Tag(
    name = "Knowledge Completeness",
    description = "Проверка полноты базы знаний классификатора моделей автомобилей"
)
public class KnowledgeCompletenessController {

    private final KnowledgeCompletenessService knowledgeCompletenessService;

    @GetMapping("/completeness-check")
    public KnowledgeCompletenessCheckResponseDto checkCompleteness() {
        return knowledgeCompletenessService.checkCompleteness();
    }

}
