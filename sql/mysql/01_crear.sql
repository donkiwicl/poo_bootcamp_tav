-- =====================================================================
-- Camping Bosque Nativo · DSY1102 Bootcamp · DÍA 13
-- Script de creación para MySQL 8
-- =====================================================================

DROP DATABASE IF EXISTS camping_bosque_nativo;
CREATE DATABASE camping_bosque_nativo CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE camping_bosque_nativo;

-- ---------------------------------------------------------------------
-- CLIENTE
-- ---------------------------------------------------------------------
CREATE TABLE cliente (
    rut       VARCHAR(12)  NOT NULL,
    nombre    VARCHAR(80)  NOT NULL,
    email     VARCHAR(100) NOT NULL,
    telefono  VARCHAR(20)  NOT NULL DEFAULT '',
    CONSTRAINT pk_cliente PRIMARY KEY (rut)
);

-- ---------------------------------------------------------------------
-- SITIO: una sola tabla para la jerarquía Sitio → SitioCarpa / Cabana.
-- La columna "tipo" indica la subclase. Las columnas que no aplican quedan en NULL.
-- ---------------------------------------------------------------------
CREATE TABLE sitio (
    codigo             VARCHAR(10)  NOT NULL,
    tipo               VARCHAR(10)  NOT NULL,          -- 'CARPA' o 'CABANA'
    nombre             VARCHAR(80)  NOT NULL,
    capacidad          INT          NOT NULL,
    tarifa_base_noche  INT          NOT NULL,
    -- solo CARPA
    tipo_suelo         VARCHAR(10)  NULL,
    con_sombra         BOOLEAN      NULL,
    con_enchufe        BOOLEAN      NULL,
    -- solo CABANA
    dormitorios        INT          NULL,
    con_cocina         BOOLEAN      NULL,
    CONSTRAINT pk_sitio PRIMARY KEY (codigo),
    CONSTRAINT ck_sitio_tipo CHECK (tipo IN ('CARPA', 'CABANA')),
    CONSTRAINT ck_sitio_capacidad CHECK (capacidad BETWEEN 1 AND 12),
    CONSTRAINT ck_sitio_tarifa CHECK (tarifa_base_noche > 0),
    CONSTRAINT ck_sitio_suelo CHECK (tipo_suelo IS NULL OR tipo_suelo IN ('pasto', 'tierra', 'arena')),
    CONSTRAINT ck_sitio_dormitorios CHECK (dormitorios IS NULL OR dormitorios BETWEEN 1 AND 4)
);

-- ---------------------------------------------------------------------
-- RESERVA
-- ---------------------------------------------------------------------
CREATE TABLE reserva (
    id             INT          NOT NULL AUTO_INCREMENT,
    rut_cliente    VARCHAR(12)  NOT NULL,
    codigo_sitio   VARCHAR(10)  NOT NULL,
    fecha_entrada  DATE         NOT NULL,
    fecha_salida   DATE         NOT NULL,
    personas       INT          NOT NULL,
    CONSTRAINT pk_reserva PRIMARY KEY (id),
    CONSTRAINT fk_reserva_cliente FOREIGN KEY (rut_cliente) REFERENCES cliente (rut),
    CONSTRAINT fk_reserva_sitio FOREIGN KEY (codigo_sitio) REFERENCES sitio (codigo),
    CONSTRAINT ck_reserva_fechas CHECK (fecha_salida > fecha_entrada),
    CONSTRAINT ck_reserva_personas CHECK (personas >= 1)
);
