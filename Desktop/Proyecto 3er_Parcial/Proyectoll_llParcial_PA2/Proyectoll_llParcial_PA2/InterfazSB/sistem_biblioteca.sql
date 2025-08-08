-- CREACION DE TABLAS

CREATE TABLE categorias(
id_categoria int NOT NULL AUTO_INCREMENT,
nombre_categoria varchar(100) NOT NULL,
PRIMARY KEY (id_categoria),
UNIQUE KEY nombre_categoria_UNIQUE (nombre_categoria)
);
select * from categorias;

CREATE TABLE autores(
id_autor int NOT NULL AUTO_INCREMENT,
nombre varchar(100) NOT NULL,
apellido varchar(100) NOT NULL,
PRIMARY KEY (id_autor)
);
select * from autores;

CREATE TABLE libros(
id_libro int NOT NULL AUTO_INCREMENT,
titulo varchar(255) NOT NULL,
isbn varchar(20) NOT NULL,
ano_publicacion int DEFAULT NULL,
id_categoria int DEFAULT NULL,
PRIMARY KEY (id_libro),
UNIQUE KEY isbn_UNIQUE (isbn),
KEY id_categoria(id_categoria),
CONSTRAINT id_categoria FOREIGN KEY (id_categoria) REFERENCES categorias (id_categoria)
);
select * from libros;

CREATE TABLE libros_autores(
id_libro int NOT NULL,
id_autor int NOT NULL,
PRIMARY KEY (id_libro, id_autor),
KEY id_autor(id_autor),
CONSTRAINT id_autor FOREIGN KEY (id_autor) REFERENCES autores (id_autor) ON DELETE CASCADE,
CONSTRAINT id_libro FOREIGN KEY (id_libro) REFERENCES libros (id_libro) ON DELETE CASCADE
);
select * from libros_autores;

CREATE TABLE ejemplares (
id_ejemplar int NOT NULL AUTO_INCREMENT,
id_libro int NOT NULL,
codigo_ejemplar varchar(50) NOT NULL,
estado enum('Disponible','Prestado', 'Perdido', 'Reparación') DEFAULT 'Disponible',
PRIMARY KEY (id_ejemplar),
UNIQUE KEY codigo_ejemplar (codigo_ejemplar),
KEY id_libro (id_libro),
CONSTRAINT ejemplares FOREIGN KEY (id_libro) REFERENCES libros (id_libro)
);
select * from ejemplares;

CREATE TABLE empleados(
id_empleado int NOT NULL AUTO_INCREMENT,
nombre_empleado varchar(100) NOT NULL,
apellido_empleado varchar(100) NOT NULL,
cargo varchar(100) DEFAULT NULL,
fecha_contratacion date NOT NULL,
identificacion varchar(50) NOT NULL,
email varchar(255) DEFAULT NULL,
PRIMARY KEY (id_empleado),
UNIQUE KEY identificacion_UNIQUE (identificacion),
UNIQUE KEY email_UNIQUE (email)
);
select * from empleados;

CREATE TABLE usuarios(
id_usuario int NOT NULL AUTO_INCREMENT,
nombre_usuario varchar(100) NOT NULL,
apellido_usuario varchar(100) NOT NULL,
tipo_usuario enum('Estudiante', 'Docente') NOT NULL,
identificacion varchar(50) NOT NULL,
email varchar(255) DEFAULT NULL,
telefono varchar(20) DEFAULT NULL,
PRIMARY KEY (id_usuario),
UNIQUE KEY identificacion (identificacion),
UNIQUE KEY email (email)
);
select * from usuarios;

CREATE TABLE prestamos (
    id_prestamo INT AUTO_INCREMENT PRIMARY KEY,
    id_ejemplar INT NOT NULL,
    id_usuario INT NOT NULL,
    id_empleado INT NOT NULL, 
    fecha_prestamo DATETIME DEFAULT CURRENT_TIMESTAMP,
    fecha_devolucion_esperada DATE NOT NULL,
    FOREIGN KEY (id_ejemplar) REFERENCES ejemplares(id_ejemplar),
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario),
    FOREIGN KEY (id_empleado) REFERENCES empleados(id_empleado)
);
select * from prestamos;

CREATE TABLE devoluciones (
    id_devolucion INT AUTO_INCREMENT,
    id_prestamo INT UNIQUE NOT NULL, -- Un préstamo puede tener una y solo una devolución
    id_empleado INT NOT NULL, -- Agregado para registrar qué empleado realizó la devolución
    fecha_devolucion DATETIME DEFAULT CURRENT_TIMESTAMP,
    multa_generada DECIMAL(10, 2) DEFAULT 0.00,
    observaciones TEXT,
    PRIMARY KEY (id_devolucion),
    FOREIGN KEY (id_prestamo) REFERENCES prestamos(id_prestamo),
    FOREIGN KEY (id_empleado) REFERENCES empleados(id_empleado)
);
select * from devoluciones;


-- INSERCION DE DATOS A LAS TABLAS


INSERT INTO categorias (nombre_categoria) VALUES
('Ficción'),
('No Ficción'),
('Ciencia'),
('Historia'),
('Literatura Infantil'),
('Fantasía'),
('Filosofía'),
('Biografía'),
('Arte'),
('Tecnología');

select * from categorias;

INSERT INTO autores (nombre, apellido) VALUES
('Gabriel', 'García Márquez'),
('Isabel', 'Allende'),
('Stephen', 'Hawking'),
('Yuval', 'Harari'),
('Laura', 'Gallego'),
('J.K.', 'Rowling'),
('George', 'Orwell'),
('Jane', 'Austen'),
('Carlos', 'Ruiz Zafón'),
('Margaret', 'Atwood');

select * from autores;

INSERT INTO libros (titulo, isbn, ano_publicacion, id_categoria) VALUES
('Cien años de soledad', '9780307474728', 1967, (SELECT id_categoria FROM categorias WHERE nombre_categoria='Ficción')),
('La casa de los espíritus', '9780399156746', 1982, (SELECT id_categoria FROM categorias WHERE nombre_categoria='Ficción')),
('Breve historia del tiempo', '9780553380163', 1988, (SELECT id_categoria FROM categorias WHERE nombre_categoria='Ciencia')),
('Sapiens: De animales a dioses', '9780062316097', 2011, (SELECT id_categoria FROM categorias WHERE nombre_categoria='Historia')),
('Memorias de Idhún', '9788496207915', 2004, (SELECT id_categoria FROM categorias WHERE nombre_categoria='Literatura Infantil')),
('Harry Potter y la piedra filosofal', '9780747532699', 1997, (SELECT id_categoria FROM categorias WHERE nombre_categoria='Fantasía')),
('1984', '9780451524935', 1949, (SELECT id_categoria FROM categorias WHERE nombre_categoria='Ficción')),
('Orgullo y prejuicio', '9780141439518', 1813, (SELECT id_categoria FROM categorias WHERE nombre_categoria='Ficción')),
('La sombra del viento', '9788408172178', 2001, (SELECT id_categoria FROM categorias WHERE nombre_categoria='Ficción')),
('El cuento de la criada', '9780385490818', 1985, (SELECT id_categoria FROM categorias WHERE nombre_categoria='No Ficción'));

select * from libros;
 
 INSERT INTO libros_autores (id_libro, id_autor) VALUES
((SELECT id_libro FROM libros WHERE titulo='Cien años de soledad'), (SELECT id_autor FROM autores WHERE apellido='García Márquez')),
((SELECT id_libro FROM libros WHERE titulo='La casa de los espíritus'), (SELECT id_autor FROM autores WHERE apellido='Allende')),
((SELECT id_libro FROM libros WHERE titulo='Breve historia del tiempo'), (SELECT id_autor FROM autores WHERE apellido='Hawking')),
((SELECT id_libro FROM libros WHERE titulo='Sapiens: De animales a dioses'), (SELECT id_autor FROM autores WHERE apellido='Harari')),
((SELECT id_libro FROM libros WHERE titulo='Memorias de Idhún'), (SELECT id_autor FROM autores WHERE apellido='Gallego')),
((SELECT id_libro FROM libros WHERE titulo='Harry Potter y la piedra filosofal'), (SELECT id_autor FROM autores WHERE apellido='Rowling')),
((SELECT id_libro FROM libros WHERE titulo='1984'), (SELECT id_autor FROM autores WHERE apellido='Orwell')),
((SELECT id_libro FROM libros WHERE titulo='Orgullo y prejuicio'), (SELECT id_autor FROM autores WHERE apellido='Austen')),
((SELECT id_libro FROM libros WHERE titulo='La sombra del viento'), (SELECT id_autor FROM autores WHERE apellido='Ruiz Zafón')),
((SELECT id_libro FROM libros WHERE titulo='El cuento de la criada'), (SELECT id_autor FROM autores WHERE apellido='Atwood'));

select * from libros_autores;

INSERT INTO ejemplares (id_libro, codigo_ejemplar, estado) VALUES
((SELECT id_libro FROM libros WHERE titulo='Cien años de soledad'),'EJ001', 'Prestado'),
((SELECT id_libro FROM libros WHERE titulo='La casa de los espíritus'),'EJ002', 'Prestado'),
((SELECT id_libro FROM libros WHERE titulo='Breve historia del tiempo'),'EJ003', 'Disponible'),
((SELECT id_libro FROM libros WHERE titulo='Sapiens: De animales a dioses'),'EJ004', 'Disponible'),
((SELECT id_libro FROM libros WHERE titulo='Memorias de Idhún'),'EJ005', 'Reparación'),
((SELECT id_libro FROM libros WHERE titulo='Harry Potter y la piedra filosofal'),'EJ006', 'Perdido'),
((SELECT id_libro FROM libros WHERE titulo='1984'),'EJ007', 'Disponible'),
((SELECT id_libro FROM libros WHERE titulo='Orgullo y prejuicio'),'EJ008', 'Prestado'),
((SELECT id_libro FROM libros WHERE titulo='La sombra del viento'),'EJ009', 'Disponible'),
((SELECT id_libro FROM libros WHERE titulo='El cuento de la criada'),'EJ010', 'Disponible');

UPDATE ejemplares
SET estado = 'Disponible'
WHERE id_ejemplar = 5;

select * from ejemplares;

INSERT INTO usuarios (nombre_usuario, apellido_usuario, tipo_usuario, identificacion, email, telefono) VALUES
('Carlos', 'Pérez', 'Estudiante', '0801199801234', 'c.perez@yahoo.com', '9696-0000'),
('María', 'Gómez', 'Estudiante', '0501199704521', 'm.gomez@yahoo.com', '3145-4849'),
('Luis', 'Fernández', 'Docente', '0702198123498', 'l.fernandez@gmail.com', '8988-6350'),
('Ana', 'Torres', 'Estudiante', '0101199700885', 'a.torres@yahoo.com', '9567-3345'),
('Javier', 'Ruiz', 'Docente', '0312198500623', 'j.ruiz@gmail.com', '3321-2278'),
('Laura', 'Morales', 'Estudiante', '1102199604011', 'l.morales@gmail.com', '9450-2219'),
('Diego', 'Sánchez', 'Estudiante', '0210199312345', 'd.sanchez@gmail.com', '9978-0300'),
('Patricia', 'Vargas', 'Docente', '0501199103552', 'p.vargas@yahoo.com', '8786-5463'),
('Miguel', 'Ramos', 'Estudiante', '0601199903322', 'm.ramos@yahoo.es', '3233-7391'),
('Mariana', 'Castro', 'Docente', ' 0412198709187', 'm.castro@gmail.com', '9952-6710');

select * from usuarios;

INSERT INTO empleados (nombre_empleado, apellido_empleado, cargo, fecha_contratacion, identificacion, email) VALUES
('Ana', 'López', 'Bibliotecaria', '2015-08-10', '0312199522000', 'a.lopez@yahoo.com'),
('Jorge', 'Martínez', 'Asistente', '2018-02-20', '0801199722972', 'j.martinez@yahoo.com'),
('Sofía', 'García', 'Bibliotecaria', '2016-04-15', '0801199906579', 's.garcia@gmail.com'),
('Ricardo', 'Mendoza', 'Asistente', '2019-07-23', '0501199313498', 'r.mendoza@yahoo.es'),
('Elena', 'Ramírez', 'Bibliotecaria', '2020-01-10', '0712198923789', 'e.ramirez@hotmail.com'),
('Fernando', 'Castillo', 'Asistente', '2021-09-05', '0802199474123', 'f.castillo@gmail.com'),
('Luisa', 'Herrera', 'Bibliotecaria', '2017-11-30', '0601199823251', 'l.herrera@gmail.com'),
('Andrés', 'Ortega', 'Asistente', '2022-03-18', '0801198008405', 'a.ortega@yahoo.com'),
('Verónica', 'Jiménez', 'Bibliotecaria', '2014-05-22', '0401199213025', 'v.jimenez@yahoo.es'),
('Pedro', 'Díaz', 'Asistente', '2023-02-01', '0801199756315', 'p.diaz@gmail.com');

select * from empleados;

INSERT INTO prestamos (id_ejemplar, id_usuario, id_empleado, fecha_devolucion_esperada) VALUES
((SELECT id_ejemplar FROM ejemplares WHERE codigo_ejemplar='EJ002'), 2, 2, '2025-06-20'),
((SELECT id_ejemplar FROM ejemplares WHERE codigo_ejemplar='EJ004'), 3, 6, '2025-07-01'),
((SELECT id_ejemplar FROM ejemplares WHERE codigo_ejemplar='EJ005'), 5, 9, '2025-06-25'),
((SELECT id_ejemplar FROM ejemplares WHERE codigo_ejemplar='EJ008'), 7, 8, '2025-07-10'),
((SELECT id_ejemplar FROM ejemplares WHERE codigo_ejemplar='EJ010'), 10, 2, '2025-06-30');

select * from prestamos;

INSERT INTO devoluciones (id_prestamo, id_empleado, multa_generada, observaciones) VALUES
(1, 1, 0.00, 'Devuelto en buen estado'),
(2, 4, 1.50, 'Devolución tardía'),
(3, 7, 0.00, 'Sin observaciones'),
(4, 9, 3.00, 'Daño en cubierta'),
(5, 3, 0.00, 'Devuelto a tiempo');

select * from devoluciones;


-- QUERYS DE CONSULTAS AVANZADAS


SELECT 
    titulo AS Libro,
    nombre_usuario AS Usuario,
    nombre_empleado AS Empleado,
    fecha_prestamo,
    fecha_devolucion_esperada
FROM prestamos
INNER JOIN ejemplares ON prestamos.id_ejemplar = ejemplares.id_ejemplar
INNER JOIN libros ON ejemplares.id_libro = libros.id_libro
INNER JOIN usuarios ON prestamos.id_usuario = usuarios.id_usuario
INNER JOIN empleados ON prestamos.id_empleado = empleados.id_empleado;


SELECT 
    titulo AS Libro,
    nombre_usuario AS Usuario,
    fecha_devolucion,
    multa_generada
FROM devoluciones
INNER JOIN prestamos ON devoluciones.id_prestamo = prestamos.id_prestamo
INNER JOIN ejemplares ON prestamos.id_ejemplar = ejemplares.id_ejemplar
INNER JOIN libros ON ejemplares.id_libro = libros.id_libro
INNER JOIN usuarios ON prestamos.id_usuario = usuarios.id_usuario
WHERE multa_generada > 0;


SELECT 
    titulo AS Libro,
    codigo_ejemplar,
    estado
FROM ejemplares
INNER JOIN libros ON ejemplares.id_libro = libros.id_libro
WHERE estado = 'Prestado';


SELECT tipo_usuario, COUNT(*) AS total_prestamos
FROM prestamos
INNER JOIN usuarios ON prestamos.id_usuario = usuarios.id_usuario
GROUP BY tipo_usuario;


SELECT titulo, COUNT(prestamos.id_prestamo) AS veces_prestado
FROM prestamos
INNER JOIN ejemplares ON prestamos.id_ejemplar = ejemplares.id_ejemplar
INNER JOIN libros ON ejemplares.id_libro = libros.id_libro
GROUP BY libros.id_libro
ORDER BY veces_prestado DESC
LIMIT 5;


SELECT nombre_usuario, apellido_usuario, COUNT(prestamos.id_prestamo) AS total_prestamos
FROM usuarios
INNER JOIN prestamos ON usuarios.id_usuario = prestamos.id_usuario
GROUP BY usuarios.id_usuario
ORDER BY total_prestamos DESC;


SELECT nombre_usuario, apellido_usuario, SUM(multa_generada) AS total_multa
FROM devoluciones
INNER JOIN prestamos ON devoluciones.id_prestamo = prestamos.id_prestamo
INNER JOIN usuarios ON prestamos.id_usuario = usuarios.id_usuario
GROUP BY usuarios.id_usuario
HAVING total_multa > 0;


SELECT titulo, ano_publicacion
FROM libros
ORDER BY ano_publicacion DESC
LIMIT 5;


SELECT fecha_prestamo, COUNT(*) AS total_prestamos
FROM prestamos
GROUP BY fecha_prestamo
HAVING total_prestamos > 3;


SELECT titulo, COUNT(*) AS ejemplares_disponibles
FROM ejemplares
INNER JOIN libros ON ejemplares.id_libro = libros.id_libro
WHERE estado = 'Disponible'
GROUP BY libros.id_libro
ORDER BY ejemplares_disponibles DESC
LIMIT 3;


SELECT nombre_usuario, apellido_usuario
FROM usuarios
WHERE id_usuario NOT IN (
    SELECT id_usuario
    FROM prestamos
    WHERE fecha_prestamo >= DATE_SUB(CURDATE(), INTERVAL 6 MONTH)
);

-- Indices para filtrar el estado o disponibilidad de los ejemplares, fecha de prestamo, usuarios

ALTER TABLE ejemplares ADD INDEX idx_estado (estado);
ALTER TABLE prestamos ADD INDEX idx_fecha_prestamo (fecha_prestamo);
ALTER TABLE usuarios ADD INDEX idx_tipo_usuario (tipo_usuario);

-- Indices para joins prestamos y devoluciones

ALTER TABLE prestamos ADD INDEX idx_id_usuario (id_usuario);
ALTER TABLE devoluciones ADD INDEX idx_id_empleado (id_empleado);

-- Indice compuesto para filtros combinados

ALTER TABLE ejemplares ADD INDEX idx_estado_libro (estado, id_libro);