-- Script de Base de Datos SQLite - Proyecto VeciShare (Hito Final)
-- Motor: SQLite 3

DROP TABLE IF EXISTS publicaciones;

CREATE TABLE publicaciones (
    id TEXT PRIMARY KEY,
    titulo TEXT NOT NULL,
    descripcion TEXT,
    categoria TEXT,
    modalidad TEXT,
    estado_conservacion TEXT,
    estado TEXT,
    propietario TEXT,
    reputacion REAL,
    distancia INTEGER,
    duracion INTEGER
);

-- Datos de ejemplo iniciales (Semilla / Seeding)
INSERT INTO publicaciones (id, titulo, descripcion, categoria, modalidad, estado_conservacion, estado, propietario, reputacion, distancia, duracion) VALUES
('P001', 'Taladro percutor 600 W', 'Taladro con juego de brocas para concreto y madera. Ideal para colgar cuadros o repisas.', 'Herramientas', 'PRESTAMO', 'Buen estado', 'DISPONIBLE', 'Carlos Ramírez', 4.8, 250, 3),
('P002', 'Escalera de aluminio 6 peldaños', 'Escalera plegable que soporta hasta 120 kg. Se entrega limpia y revisada.', 'Herramientas', 'PRESTAMO', 'Como nuevo', 'RESERVADO', 'Lucía Torres', 4.6, 400, 2),
('P003', 'Carpa para 4 personas', 'Carpa impermeable con estacas y bolsa de transporte. Perfecta para un fin de semana de campamento.', 'Deportes y camping', 'PRESTAMO', 'Buen estado', 'DISPONIBLE', 'Jorge Espinoza', 4.9, 700, 5),
('P004', 'Coche de bebé plegable', 'Coche liviano con capota y canasta. Mi hija ya creció y quiero que lo aproveche otra familia.', 'Bebés y niños', 'DONACION', 'Usado', 'DISPONIBLE', 'María Huamán', 5.0, 150, 0),
('P005', 'Libros de Cálculo I y II', 'Libros universitarios en buen estado. Los cambio por libros de física o programación.', 'Libros', 'INTERCAMBIO', 'Buen estado', 'DISPONIBLE', 'Ana Céspedes', 4.5, 900, 0);
