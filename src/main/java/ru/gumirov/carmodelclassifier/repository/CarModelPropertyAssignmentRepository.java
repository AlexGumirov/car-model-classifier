package ru.gumirov.carmodelclassifier.repository;

import java.util.*;

import org.springframework.data.jpa.repository.*;
import ru.gumirov.carmodelclassifier.entity.*;

public interface CarModelPropertyAssignmentRepository extends JpaRepository<CarModelPropertyAssignmentEntity, Long> {

    List<CarModelPropertyAssignmentEntity> findAllByCarModelPropertyId(Long carModelPropertyId);

    List<CarModelPropertyAssignmentEntity> findAllByCarModelPropertyCarModelId(Long carModelId);

    List<CarModelPropertyAssignmentEntity> findAllByCarModelPropertyPropertyId(Long propertyId);

    @EntityGraph(attributePaths = {
        "carModelProperty",
        "carModelProperty.carModel",
        "carModelProperty.property",
        "categoricalValue"
    })
    List<CarModelPropertyAssignmentEntity> findAllBy();

}
