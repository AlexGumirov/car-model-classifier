package ru.gumirov.carmodelclassifier.repository;

import java.util.*;

import org.springframework.data.jpa.repository.*;
import ru.gumirov.carmodelclassifier.entity.*;

public interface CarPropertyRepository extends JpaRepository<CarPropertyEntity, Long> {

    boolean existsByCode(String code);

    List<CarPropertyEntity> findAllByCodeIn(Collection<String> codes);

}
