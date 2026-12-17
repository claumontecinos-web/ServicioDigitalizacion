-- DROP DATABASE digitalizacion;
CREATE DATABASE digitalizacion;
USE digitalizacion;


-- 1. Crear tabla tipo
CREATE TABLE tipo (
      id INT AUTO_INCREMENT PRIMARY KEY,
      nombre VARCHAR(100) NOT NULL
);

-- 2. Crear tabla institucion
CREATE TABLE institucion (
     id INT AUTO_INCREMENT PRIMARY KEY,
     nombre VARCHAR(150) NOT NULL
);

-- 3. Crear tabla servicio (referencia a tipo e institucion)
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
    FOREIGN KEY (id_tipo) REFERENCES tipo(id),
    FOREIGN KEY (id_institucion) REFERENCES institucion(id)
);

-- 4. Poblar tablas maestras
INSERT INTO tipo (nombre) VALUES
    ('Documento'),
    ('Fotografia'),
    ('Plano');

INSERT INTO institucion (nombre) VALUES
    ('Ministerio de Educación'),
    ('Archivo Nacional de Chile'),
    ('Biblioteca Nacional'),
    ('Museo Histórico Nacional');

-- 5. Poblar tabla servicio
INSERT INTO servicio (codigo,descripcion,fecha,paginas,conservacion,resolucion,color,cantidad_imagenes,cantidad_laminas,formato,estado,id_tipo,id_institucion)
VALUES
-- Documento Encuadernado (id_tipo = 1)
('DIG-001', 'Expedientes académicos históricos 2025', '2026-12-01', 150, 'Normal', NULL, NULL, NULL, NULL, NULL, 'Registrado', 1, 1),
('DIG-002', 'Actas fundacionales deterioradas siglo XX', '2026-12-03', 320, 'Delicada', NULL, NULL, NULL, NULL, NULL, 'En Proceso', 1, 2),
('DIG-005', 'Decretos ministeriales encuadernados', '2026-12-10', 210, 'Normal', NULL, NULL, NULL, NULL, NULL, 'Registrado', 1, 1),

-- Fotografía (id_tipo = 2)
('DIG-003', 'Retratos de fundadores siglo XIX', '2026-12-05', NULL, NULL, '1200', FALSE, 25, NULL, NULL, 'Listo', 2, 4),
('DIG-004', 'Inauguración escuela central y archivos gráficos', '2026-12-08', NULL, NULL, '600', TRUE, 18, NULL, NULL, 'Cerrado', 2, 3),

-- Plano (id_tipo = 3)
('DIG-006', 'Planos arquitectónicos campus central', '2026-12-12', NULL, NULL, NULL, NULL, NULL, 12, 'A0', 'Registrado', 3, 2),
('DIG-007', 'Planos redes eléctricas edificio norte', '2026-12-14', NULL, NULL, NULL, NULL, NULL, 8, 'A1', 'En Proceso', 3, 3);