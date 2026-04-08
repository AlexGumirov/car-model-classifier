package ru.gumirov.carmodelclassifier.mapper;

import java.util.*;

import org.mapstruct.*;
import ru.gumirov.carmodelclassifier.dto.carModel.*;
import ru.gumirov.carmodelclassifier.dto.carModelClassification.*;
import ru.gumirov.carmodelclassifier.entity.*;

@Mapper(
    componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.ERROR,
    uses = CarModelMapper.class
)
public interface CarModelClassificationMapper {

    CarModelClassificationRejectedCarModelDto toRejectedCarModel(
        CarModelEntity carModel,
        CarModelClassificationRejectionReasonDto rejectionReason
    );

    CarModelClassificationResponseDto toResponse(
        List<CarModelResponseDto> matchedCarModels,
        List<CarModelClassificationRejectedCarModelDto> rejectedCarModels
    );

}
