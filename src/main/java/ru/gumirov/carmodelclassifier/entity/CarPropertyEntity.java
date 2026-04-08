package ru.gumirov.carmodelclassifier.entity;

import jakarta.persistence.*;
import lombok.*;
import ru.gumirov.carmodelclassifier.enumeration.*;

@Getter
@Setter
@Entity
@Table(name = "car_property")
public class CarPropertyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String code;

    @Column(nullable = false, unique = true, length = 255)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "value_type", nullable = false, length = 30)
    private CarPropertyValueType valueType;

}
