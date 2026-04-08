package ru.gumirov.carmodelclassifier.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@Table(name = "car_model_property_assignment")
public class CarModelPropertyAssignmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(name = "car_model_property_id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private CarModelPropertyEntity carModelProperty;

    @Column(name = "numeric_min")
    private Integer numericMin;

    @Column(name = "numeric_max")
    private Integer numericMax;

    @JoinColumn(name = "categorical_value_id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CarPropertyPossibleValueEntity categoricalValue;

}
