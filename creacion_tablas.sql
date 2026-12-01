CREATE DATABASE IF NOT EXISTS aeromaintenance;

USE aeromaintenance;

CREATE TABLE IF NOT EXISTS aeronaves (
    matricula VARCHAR(20) PRIMARY KEY,
    fabricante VARCHAR(100) NOT NULL,
    modelo VARCHAR(100) NOT NULL,
    anio_fabricacion INT NOT NULL,
    estado VARCHAR(30) NOT NULL DEFAULT 'Operativa',
    tipo VARCHAR(20) NOT NULL,
    capacidad_pasajeros INT,
    capacidad_carga DOUBLE
);

CREATE TABLE IF NOT EXISTS motores (
    numero_serie VARCHAR(50) PRIMARY KEY,
    fabricante VARCHAR(100) NOT NULL,
    modelo VARCHAR(100) NOT NULL,
    horas_vuelo DOUBLE NOT NULL,
    estado VARCHAR(30) NOT NULL DEFAULT 'Operativo',
    matricula VARCHAR(20) NOT NULL,
    posicion INT NOT NULL,

    CHECK (horas_vuelo >= 0),
    CHECK (posicion IN (1, 2)),

    UNIQUE (matricula, posicion),

    FOREIGN KEY (matricula)
        REFERENCES aeronaves(matricula)
        ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS tecnicos (
    id_tecnico INT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    especialidad VARCHAR(100) NOT NULL,
    numero_licencia VARCHAR(50) NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE,

    CHECK (id_tecnico > 0)
);

CREATE TABLE IF NOT EXISTS ordenes_mantenimiento (
    id_orden INT PRIMARY KEY,
    descripcion VARCHAR(500) NOT NULL,
    fecha_creacion DATE NOT NULL,
    estado VARCHAR(30) NOT NULL DEFAULT 'Pendiente',
    matricula VARCHAR(20) NOT NULL,
    id_tecnico INT NOT NULL,

    CHECK (id_orden > 0),
    CHECK (estado IN (
        'Pendiente',
        'En proceso',
        'Completada',
        'Cancelada'
    )),

    FOREIGN KEY (matricula)
        REFERENCES aeronaves(matricula),

    FOREIGN KEY (id_tecnico)
        REFERENCES tecnicos(id_tecnico)
);

CREATE TABLE IF NOT EXISTS inspecciones (
    id_inspeccion INT PRIMARY KEY,
    descripcion VARCHAR(500) NOT NULL,
    fecha DATE NOT NULL,
    resultado VARCHAR(500) NOT NULL DEFAULT 'Pendiente',
    id_orden INT NOT NULL,

    CHECK (id_inspeccion > 0),

    FOREIGN KEY (id_orden)
        REFERENCES ordenes_mantenimiento(id_orden)
);

CREATE TABLE IF NOT EXISTS hangares (
    id_hangar INT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    ubicacion VARCHAR(150) NOT NULL,
    capacidad INT NOT NULL,

    CHECK (id_hangar > 0),
    CHECK (capacidad > 0)
);

CREATE TABLE IF NOT EXISTS hangar_aeronave (
    id_hangar INT NOT NULL,
    matricula VARCHAR(20) NOT NULL,

    PRIMARY KEY (id_hangar, matricula),

    UNIQUE (matricula),

    FOREIGN KEY (id_hangar)
        REFERENCES hangares(id_hangar)
        ON DELETE CASCADE,

    FOREIGN KEY (matricula)
        REFERENCES aeronaves(matricula)
        ON DELETE CASCADE
);
