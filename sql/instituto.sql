-- 									ESCUELA POLITÉCNICA NACIONAL
-- 									PROGRAMACIÓN ORIENTADA A OBJETOS 
-- NOMOBRE: Melva P. Suarez
-- -------------------------------------------------------------------------------------------------------------------------------------------------

DROP DATABASE IF EXISTS instituto;
CREATE DATABASE instituto CHARACTER SET utf8mb4;
USE instituto;

-- 1. Tabla estudiantes
CREATE TABLE estudiantes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    carrera VARCHAR(100) NOT NULL,
    edad INT NOT NULL,
    promedio DECIMAL(5,2) NOT NULL
);

-- 2. Tabla asignaturas
CREATE TABLE asignaturas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    creditos INT NOT NULL
);

-- 3. Tabla usuarios (Estructura del PDF)
CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    perfil ENUM('ESTUDIANTE','PROFESOR') NOT NULL,
    estudiante_id INT UNIQUE,
    FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
    CHECK ((perfil='ESTUDIANTE' AND estudiante_id IS NOT NULL) OR (perfil='PROFESOR' AND estudiante_id IS NULL))
);

-- 4. Tabla notas (Estructura del PDF)
CREATE TABLE notas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    estudiante_id INT NOT NULL,
    asignatura_id INT NOT NULL,
    profesor_id INT NOT NULL,
    calificacion DECIMAL(4,2) NOT NULL,
    FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
    FOREIGN KEY (asignatura_id) REFERENCES asignaturas(id),
    FOREIGN KEY (profesor_id) REFERENCES usuarios(id),
    CHECK (calificacion BETWEEN 0 AND 10),
    UNIQUE (estudiante_id, asignatura_id)
);

-- ==========================================
-- INSERTS (10 por tabla)
-- ==========================================

-- Insertar Asignaturas
INSERT INTO asignaturas (nombre, creditos) VALUES
('Programación Orientada a Objetos', 4), 
('Base de Datos', 4), 
('Estructura de Datos', 5),
('Redes de Computadoras', 4), 
('Sistemas Operativos', 4), 
('Cálculo Diferencial', 5),
('Física Mecánica', 5), 
('Álgebra Lineal', 4), 
('Ingeniería de Software', 3), 
('Ciberseguridad', 3);

-- Insertar Estudiantes (Se cambió Sofia Torres por David Mendez)
INSERT INTO estudiantes (nombre, apellido, carrera, edad, promedio) VALUES
('Ana', 'Lopez', 'Software', 20, 9.20), 
('Luis', 'Perez', 'Redes', 21, 8.50),
('Carlos', 'Mendoza', 'Software', 22, 8.75), 
('Maria', 'Gonzalez', 'Redes', 19, 9.10),
('Pedro', 'Ramirez', 'Sistemas', 23, 7.80), 
('David', 'Mendez', 'Software', 20, 9.50),
('Diego', 'Castillo', 'Redes', 21, 8.20), 
('Valeria', 'Morales', 'Ciberseguridad', 22, 9.30),
('Andres', 'Vargas', 'Sistemas', 24, 7.95), 
('Camila', 'Herrera', 'Software', 18, 9.80);

-- Insertar Usuarios (2 profesores y 8 estudiantes)
INSERT INTO usuarios (usuario, contrasena, perfil, estudiante_id) VALUES
('profesor', SHA2('profe123',256), 'PROFESOR', NULL),
('profesor2', SHA2('profe456',256), 'PROFESOR', NULL),
('ana', SHA2('ana123',256), 'ESTUDIANTE', 1),
('luis', SHA2('luis123',256), 'ESTUDIANTE', 2),
('carlos', SHA2('carlos123',256), 'ESTUDIANTE', 3),
('maria', SHA2('maria123',256), 'ESTUDIANTE', 4),
('pedro', SHA2('pedro123',256), 'ESTUDIANTE', 5),
('david', SHA2('david123',256), 'ESTUDIANTE', 6),
('diego', SHA2('diego123',256), 'ESTUDIANTE', 7),
('valeria', SHA2('valeria123',256), 'ESTUDIANTE', 8);

-- Insertar Notas (Nota de David Mendez en lugar de Sofia)
INSERT INTO notas (estudiante_id, asignatura_id, profesor_id, calificacion) VALUES
(1, 1, 1, 9.50), -- Ana en POO (Profesor 1)
(1, 2, 1, 8.75), -- Ana en BD (Profesor 1)
(2, 1, 1, 8.00), -- Luis en POO (Profesor 1)
(2, 4, 2, 7.50), -- Luis en Redes (Profesor 2)
(3, 1, 1, 9.00), -- Carlos en POO (Profesor 1)
(3, 3, 2, 8.25), -- Carlos en Estructura (Profesor 2)
(4, 2, 1, 9.80), -- Maria en BD (Profesor 1)
(4, 5, 2, 9.10), -- Maria en Sistemas (Profesor 2)
(5, 6, 1, 7.00), -- Pedro en Cálculo (Profesor 1)
(6, 9, 2, 9.50); -- David en Ing. Software (Profesor 2)
-- Revisar Tablas 
SELECT * FROM estudiantes;
SELECT * FROM usuarios;
SELECT * FROM asignaturas;
SELECT * FROM notas;

