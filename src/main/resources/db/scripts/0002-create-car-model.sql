create table car_model
(
    id   bigserial primary key,
    code varchar(100) not null unique,
    name varchar(255) not null unique
);
