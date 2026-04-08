package ru.gumirov.carmodelclassifier.mapper;

import org.mapstruct.*;
import ru.gumirov.carmodelclassifier.dto.knowledgeCompleteness.*;
import ru.gumirov.carmodelclassifier.entity.*;

@Mapper(
    componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.ERROR,
    uses = {
        CarModelMapper.class,
        CarPropertyMapper.class
    }
)
public interface KnowledgeCompletenessMapper {

    @Mapping(target = "carModel", source = "carModel")
    @Mapping(target = "property", source = "property")
    KnowledgeCompletenessIssueDto toIssue(
        CarModelEntity carModel,
        CarPropertyEntity property,
        String issueCode,
        String message
    );

}
