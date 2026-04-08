create table car_property_possible_value
(
    id               bigserial primary key,
    property_id      bigint not null references car_property (id) on delete cascade,
    numeric_min      integer,
    numeric_max      integer,
    categorical_code varchar(100),
    categorical_name varchar(255),

    constraint chk_property_value_numeric_range
        check (
            (numeric_min is null and numeric_max is null)
                or
            (numeric_min is not null and numeric_max is not null and numeric_min <= numeric_max)
            ),

    constraint chk_property_value_content
        check (
            (numeric_min is not null and numeric_max is not null and categorical_code is null and
             categorical_name is null)
                or
            (numeric_min is null and numeric_max is null and categorical_code is not null and
             categorical_name is not null)
            ),

    constraint uq_property_possible_value_categorical
        unique (property_id, categorical_code),

    constraint uq_property_possible_value_numeric
        unique (property_id, numeric_min, numeric_max)
);
