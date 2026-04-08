package ru.gumirov.carmodelclassifier.repository;

import java.util.*;

import org.springframework.data.jpa.repository.*;
import ru.gumirov.carmodelclassifier.entity.*;

public interface CarPropertyPossibleValueRepository extends JpaRepository<CarPropertyPossibleValueEntity, Long> {

    List<CarPropertyPossibleValueEntity> findAllByPropertyId(Long propertyId);

    Optional<CarPropertyPossibleValueEntity> findByPropertyIdAndCategoricalCodeIgnoreCase(
        Long propertyId,
        String categoricalCode
    );

    boolean existsByPropertyIdAndCategoricalCode(Long propertyId, String categoricalCode);

    boolean existsByPropertyIdAndCategoricalCodeAndIdNot(
        Long propertyId,
        String categoricalCode,
        Long id
    );

    @EntityGraph(attributePaths = "property")
    List<CarPropertyPossibleValueEntity> findAllBy();

}
