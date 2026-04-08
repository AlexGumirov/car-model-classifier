package ru.gumirov.carmodelclassifier.repository;

import org.springframework.data.jpa.repository.*;
import ru.gumirov.carmodelclassifier.entity.*;

public interface CarModelRepository extends JpaRepository<CarModelEntity, Long> {

    boolean existsByCode(String code);

}
