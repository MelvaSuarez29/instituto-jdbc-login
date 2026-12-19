-- 												ESCUELA POLITÉCNICA NACIONAL
-- 							     		 	 PROGRAMACIÓN ORIENTADA A OBJETOS
-- 								Sistema académico con login Instituto JDBC Login — Versión JavaFX
-- Nombre: Melva P. Suarez
-- -------------------------------------------------------------------------------------------------------------------------------------------------
-- Base de datos: instituto
-- Datos requeridos: 			 8 estudiantes | 6 asignaturas  | 10 usuarios | 15 notas
-- Datos en este script:        10 estudiantes | 10 asignaturas | 12 usuarios | 16 notas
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

-- 3. Tabla usuarios
--    CHECK garantiza: 
-- 				ESTUDIANTE → estudiante_id NOT NULL
-- 				ROFESOR   → estudiante_id NULL

CREATE TABLE usuarios (
	id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    perfil ENUM('ESTUDIANTE','PROFESOR') NOT NULL,
    estudiante_id INT UNIQUE,
    FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
    CHECK ((perfil='ESTUDIANTE' AND estudiante_id IS NOT NULL) OR (perfil='PROFESOR'  AND estudiante_id IS NULL))
);

-- 4. Tabla notas
--    CHECK: calificacion entre 0 y 10
--    UNIQUE: una sola nota por (estudiante, asignatura)

CREATE TABLE notas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    estudiante_id INT NOT NULL,
	asignatura_id INT NOT NULL,
    profesor_id INT NOT NULL,
    calificacion DECIMAL(4,2) NOT NULL,
    FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
    FOREIGN KEY (asignatura_id) REFERENCES asignaturas(id),
    FOREIGN KEY (profesor_id)   REFERENCES usuarios(id),
    CHECK (calificacion BETWEEN 0 AND 10),
    UNIQUE (estudiante_id, asignatura_id)
);

-- ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
-- DATOS DE PRUEBA (ficticios)
-- Asignaturas (10 — mínimo requerido: 6)

INSERT INTO asignaturas (nombre, creditos) 
VALUES
	('Programación Orientada a Objetos', 4),
	('Base de Datos',                    4),
	('Estructura de Datos',              5),
    ('Redes de Computadoras',            4),
    ('Sistemas Operativos',              4),
    ('Cálculo Diferencial',              5),
    ('Física Mecánica',                  5),
    ('Álgebra Lineal',                   4),
    ('Ingeniería de Software',           3),
	('Ciberseguridad',                   3);

-- ---------------------------------------------------------------------------------
-- Estudiantes (10 — mínimo requerido: 8)

INSERT INTO estudiantes (nombre, apellido, carrera, edad, promedio) 
VALUES
	('Ana',     'Lopez',    'Software',        20, 9.20),
    ('Luis',    'Perez',    'Redes',           21, 8.50),
    ('Carlos',  'Mendoza',  'Software',        22, 8.75),
	('Maria',   'Gonzalez', 'Redes',           19, 9.10),
	('Pedro',   'Ramirez',  'Sistemas',        23, 7.80),
    ('David',   'Mendez',   'Software',        20, 9.50),
	('Diego',   'Castillo', 'Redes',           21, 8.20),
    ('Valeria', 'Morales',  'Ciberseguridad',  22, 9.30),
    ('Andres',  'Vargas',   'Sistemas',        24, 7.95),
    ('Camila',  'Herrera',  'Software',        18, 9.80);

-- ---------------------------------------------------------------------------------
-- Usuarios (12 — mínimo requerido: 10 = 8 estudiantes + 2 profesores)
-- Los 2 profesores se insertan primero (id 1 y 2) para referenciarlos en notas.

INSERT INTO usuarios (usuario, contrasena, perfil, estudiante_id) VALUES
	('profesor',  SHA2('profe123',256),   'PROFESOR',   NULL),
	('profesor2', SHA2('profe456',256),   'PROFESOR',   NULL),
	('ana',       SHA2('ana123',256),     'ESTUDIANTE', 1),
	('luis',      SHA2('luis123',256),    'ESTUDIANTE', 2),
	('carlos',    SHA2('carlos123',256),  'ESTUDIANTE', 3),
    ('maria',     SHA2('maria123',256),   'ESTUDIANTE', 4),
	('pedro',     SHA2('pedro123',256),   'ESTUDIANTE', 5),
	('david',     SHA2('david123',256),   'ESTUDIANTE', 6),
    ('diego',     SHA2('diego123',256),   'ESTUDIANTE', 7),
    ('valeria',   SHA2('valeria123',256), 'ESTUDIANTE', 8),
	('andres',    SHA2('andres123',256),  'ESTUDIANTE', 9),
    ('camila',    SHA2('camila123',256),  'ESTUDIANTE', 10);

-- ---------------------------------------------------------------------------------
-- Notas (16 — mínimo requerido: 15)
-- Profesor 1 = 'profesor'   |   Profesor 2 = 'profesor2'

INSERT INTO notas (estudiante_id, asignatura_id, profesor_id, calificacion) VALUES
--  Notas originales (10) 
(1, 1, 1, 9.50),   -- Ana     en POO          (Profesor 1)
(1, 2, 1, 8.75),   -- Ana     en BD           (Profesor 1)
(2, 1, 1, 8.00),   -- Luis    en POO          (Profesor 1)
(2, 4, 2, 7.50),   -- Luis    en Redes        (Profesor 2)
(3, 1, 1, 9.00),   -- Carlos  en POO          (Profesor 1)
(3, 3, 2, 8.25),   -- Carlos  en Estructura   (Profesor 2)
(4, 2, 1, 9.80),   -- Maria   en BD           (Profesor 1)
(4, 5, 2, 9.10),   -- Maria   en Sistemas     (Profesor 2)
(5, 6, 1, 7.00),   -- Pedro   en Cálculo      (Profesor 1)
(6, 9, 2, 9.50),   -- David   en Ing.Software (Profesor 2)
--  Notas NUEVAS (6) — para superar el mínimo de 15 ▼
(7,  1, 1, 8.50),  -- Diego   en POO          (Profesor 1)
(7,  2, 1, 8.75),  -- Diego   en BD           (Profesor 1)
(8,  2, 1, 9.60),  -- Valeria en BD           (Profesor 1)
(8, 10, 2, 9.25),  -- Valeria en Ciberseg.    (Profesor 2)
(9,  5, 2, 7.90),  -- Andres  en Sistemas     (Profesor 2)
(10, 1, 1, 9.75);  -- Camila  en POO          (Profesor 1)

-- --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
-- VERIFICACIÓN 

-- 1) Conteo de filas

SELECT 
	'estudiantes' AS tabla, 
    COUNT(*) AS total, 8  AS minimo 
FROM estudiantes

UNION ALL
SELECT 
	'asignaturas',          
	COUNT(*), 6  
FROM asignaturas
    
UNION ALL
SELECT 
	'usuarios',  
    COUNT(*), 10 
FROM usuarios

UNION ALL
SELECT 
	'notas',
    COUNT(*),  15 
FROM notas;


-- 2) Detalle de las tablas
SELECT * FROM estudiantes;
SELECT * FROM usuarios;
SELECT * FROM asignaturas;
SELECT * FROM notas;


-- 3) Integridad: ningún profesor_id debe ser estudiante
SELECT 'Notas con profesor_id inválido' AS check_name, COUNT(*) AS total
FROM notas n
         JOIN usuarios u ON n.profesor_id = u.id
WHERE u.perfil <> 'PROFESOR';



-- 4) Integridad: todo usuario ESTUDIANTE tiene estudiante_id válido
SELECT 'Usuarios ESTUDIANTE sin estudiante_id' AS check_name, COUNT(*) AS total
FROM usuarios u
         LEFT JOIN estudiantes e ON u.estudiante_id = e.id
WHERE u.perfil = 'ESTUDIANTE' AND e.id IS NULL;



-- 5) Vista rápida de usuarios ↔ estudiantes
SELECT u.id AS usuario_id, u.usuario, u.perfil,
       e.id AS estudiante_id, e.nombre, e.apellido
FROM usuarios u
         LEFT JOIN estudiantes e ON u.estudiante_id = e.id
ORDER BY u.id;

