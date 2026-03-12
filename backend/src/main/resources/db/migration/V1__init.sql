CREATE TABLE artista (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(255),
    bio VARCHAR(255),
    pais VARCHAR(255)
);

CREATE TABLE obra (
    id BIGSERIAL PRIMARY KEY,
    titulo VARCHAR(255),
    descripcion VARCHAR(255),
    precio NUMERIC(12,2),
    artista_id BIGINT,
    categoria_id BIGINT,
    imagen_url VARCHAR(255)
);

CREATE TABLE categoria (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(255),
    descripcion VARCHAR(255)
);

CREATE TABLE cliente (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(255),
    email VARCHAR(255),
    telefono VARCHAR(255),
    direccion VARCHAR(255)
);

CREATE TABLE venta (
    id BIGSERIAL PRIMARY KEY,
    cliente_id BIGINT,
    fecha TIMESTAMP,
    total NUMERIC(12,2),
    estado VARCHAR(255)
);

CREATE TABLE venta_detalle (
    id BIGSERIAL PRIMARY KEY,
    venta_id BIGINT,
    producto_id BIGINT,
    cantidad INT,
    precio_unitario NUMERIC(12,2),
    subtotal NUMERIC(12,2)
);

CREATE TABLE usuario (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(255) UNIQUE,
    password VARCHAR(255),
    role VARCHAR(255),
    enabled BOOLEAN
);
