CREATE DATABASE BD2_TRASLAVINA;
USE BD2_TRASLAVINA;

CREATE TABLE proveedores (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre_proveedor VARCHAR(100) NOT NULL,
    direccion VARCHAR(150),
    apoderado_legal VARCHAR(100)
);

CREATE TABLE productos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre_producto VARCHAR(100) NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    proveedor_id BIGINT,
    CONSTRAINT fk_proveedor
        FOREIGN KEY (proveedor_id)
        REFERENCES proveedores(id)
);

-- Proveedores
INSERT INTO proveedores (nombre_proveedor, direccion, apoderado_legal) VALUES
('Proveedor Andes', 'Av. Lima 123', 'Carlos Pérez'),
('Proveedor Pacífico', 'Jr. Mar 456', 'Ana Torres'),
('Proveedor Sierra', 'Calle Sol 789', 'Luis Gómez');

-- Productos
INSERT INTO productos (nombre_producto, cantidad, precio_unitario, proveedor_id) VALUES
('Arroz', 50, 4.50, 1),
('Azúcar', 30, 3.20, 2),
('Aceite', 20, 9.80, 3);
