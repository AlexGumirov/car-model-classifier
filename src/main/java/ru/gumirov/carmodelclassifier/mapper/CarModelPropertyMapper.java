package ru.gumirov.carmodelclassifier.mapper;

import org.mapstruct.*;
import ru.gumirov.carmodelclassifier.dto.carModelProperty.*;
import ru.gumirov.carmodelclassifier.entity.*;

@Mapper(
    componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.ERROR,
    uses = {
        CarModelMapper.class,
        CarPropertyMapper.class
    }
)
public interface CarModelPropertyMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "carModel", ignore = true)
    @Mapping(target = "property", ignore = true)
    CarModelPropertyEntity toEntity(CarModelPropertyRequestDto dto);

    CarModelPropertyResponseDto toDto(CarModelPropertyEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "carModel", ignore = true)
    @Mapping(target = "property", ignore = true)
    void update(
        @MappingTarget CarModelPropertyEntity entity,
        CarModelPropertyRequestDto dto
    );

}
