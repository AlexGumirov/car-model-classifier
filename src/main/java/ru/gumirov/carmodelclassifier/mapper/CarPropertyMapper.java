package ru.gumirov.carmodelclassifier.mapper;

import org.mapstruct.*;
import ru.gumirov.carmodelclassifier.dto.carProperty.*;
import ru.gumirov.carmodelclassifier.entity.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface CarPropertyMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "code", ignore = true)
    CarPropertyEntity toEntity(CarPropertyRequestDto dto);

    CarPropertyResponseDto toDto(CarPropertyEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "code", ignore = true)
    void update(@MappingTarget CarPropertyEntity entity, CarPropertyRequestDto dto);

}
