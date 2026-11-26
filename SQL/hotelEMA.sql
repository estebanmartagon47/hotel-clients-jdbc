-- ============================================================
-- Tema 2: Persistencia en bases de datos relacionales
-- Base de datos hotelEMA con la tabla clienteEMA
-- ============================================================

DROP DATABASE IF EXISTS hotelEMA;
CREATE DATABASE hotelEMA DEFAULT CHARACTER SET utf8mb4;
USE hotelEMA;

-- Seis campos, uno por cada atributo de la clase ClienteEMA:
--   int    idCliente -> INT (clave primaria autoincremental)
--   String nombre, apellidos, email, dni, clave -> VARCHAR
CREATE TABLE clienteEMA (
    idCliente INT          NOT NULL AUTO_INCREMENT,
    nombre    VARCHAR(50)  NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    email     VARCHAR(100) NOT NULL,
    dni       VARCHAR(9)   NOT NULL,
    clave     VARCHAR(50)  NOT NULL,
    PRIMARY KEY (idCliente),
    UNIQUE KEY uk_clienteEMA_email (email),
    UNIQUE KEY uk_clienteEMA_dni (dni)
);
SELECT * FROM clienteEMA;