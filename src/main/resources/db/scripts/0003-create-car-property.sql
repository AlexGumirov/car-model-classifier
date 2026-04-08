create table car_property
(
    id         bigserial primary key,
    code       varchar(100) not null unique,
    name       varchar(255) not null unique,
    value_type varchar(30)  not null,

    constraint chk_car_property_value_type
        check (value_type in ('NUMERIC', 'CATEGORICAL'))
);
