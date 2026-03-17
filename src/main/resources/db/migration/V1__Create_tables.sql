-- V1__Create_tables.sql

CREATE TABLE country (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    continent VARCHAR(255) NOT NULL
);

CREATE TABLE host (
    id BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    name VARCHAR(255) NOT NULL,
    surname VARCHAR(255) NOT NULL,
    country_id BIGINT REFERENCES country(id)
);

CREATE TABLE accommodation (
    id BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMP,
    updated_at TIMESTAMP,
    name VARCHAR(255) NOT NULL,
    category VARCHAR(50) NOT NULL,
    host_id BIGINT REFERENCES host(id),
    num_rooms INTEGER NOT NULL,
    state VARCHAR(10) NOT NULL,
    is_rented BOOLEAN DEFAULT FALSE
);
