create table car_model_property_assignment
(
    id                        bigserial primary key,
    car_model_property_id bigint not null references car_model_property (id) on delete cascade,
    numeric_min               integer,
    numeric_max               integer,
    categorical_value_id      bigint references car_property_possible_value (id),

    constraint chk_assignment_numeric_range
        check (
            (numeric_min is null and numeric_max is null)
                or
            (numeric_min is not null and numeric_max is not null and numeric_min <= numeric_max)
            ),

    constraint chk_assignment_value
        check (
            (numeric_min is not null and numeric_max is not null and categorical_value_id is null)
                or
            (numeric_min is null and numeric_max is null and categorical_value_id is not null)
            ),

    constraint uq_assignment_categorical
        unique (car_model_property_id, categorical_value_id),

    constraint uq_assignment_numeric
        unique (car_model_property_id, numeric_min, numeric_max)
);
