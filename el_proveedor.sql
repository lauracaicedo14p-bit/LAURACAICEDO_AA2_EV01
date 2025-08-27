-- Script completo de base de datos para EL PROVEEDOR
CREATE DATABASE IF NOT EXISTS el_proveedor CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE el_proveedor;

DROP TABLE IF EXISTS pedidos;
DROP TABLE IF EXISTS clientes;
DROP TABLE IF EXISTS productos;

CREATE TABLE productos (
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL,
precio DECIMAL(10,2) NOT NULL
);

CREATE TABLE clientes (
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL,
telefono VARCHAR(30),
direccion VARCHAR(150)
);

CREATE TABLE pedidos (
id INT AUTO_INCREMENT PRIMARY KEY,
cliente_id INT NOT NULL,
producto_id INT NOT NULL,
cantidad INT NOT NULL,
total DECIMAL(10,2) NOT NULL,
fecha DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
FOREIGN KEY (cliente_id) REFERENCES clientes(id),
FOREIGN KEY (producto_id) REFERENCES productos(id)
);

-- Productos del negocio
INSERT INTO productos (nombre, precio) VALUES
('Masa blanca (libra)', 1200.00),
('Masa amarilla (libra)', 1400.00),
('Arepa precocida', 1200.00),
('Arepa precocida con queso', 1400.00),
('Empanadas de carne (paquete x10)', 20000.00);

-- Datos de ejemplo (opcionales)
INSERT INTO clientes (nombre, telefono, direccion) VALUES
('Juan Pérez', '3001112233', 'Calle 1 #2-3'),
('María Gómez', '3014445566', 'Carrera 4 #5-6');