package ru.gumirov.carmodelclassifier.mapper;

import org.mapstruct.*;
import ru.gumirov.carmodelclassifier.dto.carModelPropertyAssignment.*;
import ru.gumirov.carmodelclassifier.entity.*;

@Mapper(
    componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.ERROR,
    uses = {
        CarModelPropertyMapper.class,
        CarPropertyPossibleValueMapper.class
    }
)
public interface CarModelPropertyAssignmentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "carModelProperty", ignore = true)
    @Mapping(target = "categoricalValue", ignore = true)
    CarModelPropertyAssignmentEntity toEntity(CarModelPropertyAssignmentRequestDto dto);

    CarModelPropertyAssignmentResponseDto toDto(CarModelPropertyAssignmentEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "carModelProperty", ignore = true)
    @Mapping(target = "categoricalValue", ignore = true)
    void update(
        @MappingTarget CarModelPropertyAssignmentEntity entity,
        CarModelPropertyAssignmentRequestDto dto
    );

}
