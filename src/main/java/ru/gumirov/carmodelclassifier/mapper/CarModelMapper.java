package ru.gumirov.carmodelclassifier.mapper;

import org.mapstruct.*;
import ru.gumirov.carmodelclassifier.dto.carModel.*;
import ru.gumirov.carmodelclassifier.entity.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CarModelMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "code", ignore = true)
    CarModelEntity toEntity(CarModelRequestDto dto);

    CarModelResponseDto toDto(CarModelEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "code", ignore = true)
    void update(@MappingTarget CarModelEntity entity, CarModelRequestDto dto);

}
