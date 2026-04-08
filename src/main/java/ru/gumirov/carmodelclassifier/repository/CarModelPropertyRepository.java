package ru.gumirov.carmodelclassifier.repository;

import java.util.*;

import org.springframework.data.jpa.repository.*;
import ru.gumirov.carmodelclassifier.entity.*;

public interface CarModelPropertyRepository extends JpaRepository<CarModelPropertyEntity, Long> {

    List<CarModelPropertyEntity> findAllByCarModelId(Long carModelId);

    List<CarModelPropertyEntity> findAllByPropertyId(Long propertyId);

    Optional<CarModelPropertyEntity> findByCarModelIdAndPropertyId(
        Long carModelId,
        Long propertyId
    );

    @EntityGraph(attributePaths = {
        "carModel",
        "property"
    })
    List<CarModelPropertyEntity> findAllBy();

}
