package ru.gumirov.carmodelclassifier.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@Table(name = "car_property_possible_value")
public class CarPropertyPossibleValueEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "property_id", nullable = false)
    private CarPropertyEntity property;

    @Column(name = "numeric_min")
    private Integer numericMin;

    @Column(name = "numeric_max")
    private Integer numericMax;

    @Column(name = "categorical_code", length = 100)
    private String categoricalCode;

    @Column(name = "categorical_name", length = 255)
    private String categoricalName;

}
