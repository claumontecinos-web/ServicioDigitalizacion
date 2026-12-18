-- DROP DATABASE digitalizacion;
CREATE DATABASE digitalizacion;
USE digitalizacion;



CREATE TABLE tipo (
      id INT AUTO_INCREMENT PRIMARY KEY,
      nombre VARCHAR(100) NOT NULL
);


CREATE TABLE institucion (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL
);


CREATE TABLE servicio (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(50),
    descripcion VARCHAR(255),
    fecha DATE,
    estado VARCHAR(20),
    paginas INT NULL,
    conservacion VARCHAR(100) NULL,
    resolucion VARCHAR(50) NULL,
    color BOOLEAN NULL,
    cantidad_imagenes INT NULL,
    cantidad_laminas INT NULL,
    formato VARCHAR(10) NULL,
    id_tipo INT,
    id_institucion INT,
    nombre_institucion VARCHAR(150),
    FOREIGN KEY (id_tipo) REFERENCES tipo(id),
    FOREIGN KEY (id_institucion) REFERENCES institucion(id)
);


INSERT INTO tipo (nombre) VALUES
    ('Documento'),
    ('Fotografia'),
    ('Plano');

INSERT INTO institucion (nombre) VALUES
    ('Ministerio de Educación'),
    ('Archivo Nacional de Chile'),
    ('Biblioteca Nacional'),
    ('Museo Histórico Nacional');


INSERT INTO servicio (codigo, descripcion, fecha, estado, paginas, conservacion, resolucion, color, cantidad_imagenes, cantidad_laminas, formato, id_tipo, nombre_institucion) VALUES
    ('ARC-0001', 'Acta fundacional 1920', '2026-12-01', 'Registrado', 120, 'delicada', NULL, NULL, NULL, NULL, NULL, 1, 'Ministerio de Educación'),
    ('ARC-0002', 'Colección fotográfica puerto 1950', '2026-12-05', 'en proceso', NULL, NULL, '600', TRUE, 25, NULL, NULL, 2, 'Archivo Nacional'),
    ('ARC-0003', 'Planos originales estación central', '2026-12-10', 'Cerrado', NULL, NULL, NULL, NULL, NULL, 10, 'A1', 3, 'Ministerio de Obras Públicas'),
    ('ARC-0004', 'Libro de actas escolares 1935', '2026-12-12', 'Registrado', 85, 'normal', NULL, NULL, NULL, NULL, NULL, 1, 'Ministerio de Educación'),
    ('ARC-0005', 'Retratos históricos siglo XIX', '2026-12-15', 'en proceso', NULL, NULL, '300', FALSE, 40, NULL, NULL, 2, 'Museo Histórico Nacional');