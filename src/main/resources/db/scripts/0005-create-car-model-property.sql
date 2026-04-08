create table car_model_property
(
    id               bigserial primary key,
    car_model_id bigint not null references car_model (id) on delete cascade,
    property_id      bigint not null references car_property (id) on delete cascade,

    constraint uq_car_model_property
        unique (car_model_id, property_id)
);
