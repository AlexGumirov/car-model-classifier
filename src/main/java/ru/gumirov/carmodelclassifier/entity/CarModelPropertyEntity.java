package ru.gumirov.carmodelclassifier.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@Table(name = "car_model_property")
public class CarModelPropertyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(name = "car_model_id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private CarModelEntity carModel;

    @JoinColumn(name = "property_id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private CarPropertyEntity property;

}
