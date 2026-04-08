package ru.gumirov.carmodelclassifier.mapper;

import org.mapstruct.*;
import ru.gumirov.carmodelclassifier.dto.carPropertyPossibleValue.*;
import ru.gumirov.carmodelclassifier.entity.*;

@Mapper(
    componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.ERROR,
    uses = CarPropertyMapper.class
)
public interface CarPropertyPossibleValueMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "property", ignore = true)
    @Mapping(target = "categoricalCode", ignore = true)
    CarPropertyPossibleValueEntity toEntity(CarPropertyPossibleValueRequestDto dto);

    CarPropertyPossibleValueResponseDto toDto(CarPropertyPossibleValueEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "property", ignore = true)
    @Mapping(target = "categoricalCode", ignore = true)
    void update(
        @MappingTarget CarPropertyPossibleValueEntity entity,
        CarPropertyPossibleValueRequestDto dto
    );

}
