CREATE DATABASE db_ventas;
USE db_ventas;

CREATE TABLE usuario (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    correo VARCHAR(25) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL
);

CREATE TABLE cliente (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    cedula VARCHAR(10) UNIQUE NOT NULL,
    nombres VARCHAR(50) NOT NULL,
    apellidos VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE,
    telefono VARCHAR(15),
    rol VARCHAR(20) NOT NULL,
    estado BOOLEAN DEFAULT TRUE
);

-- Datos de prueba
INSERT INTO usuario (correo, password) VALUES
('admin@equinoccial.com', '12345'),
('user@equinoccial.com', 'abcde');

INSERT INTO cliente (cedula, nombres, apellidos, email, telefono, rol, estado) VALUES
('0102030405', 'Juan', 'Perez', 'juan@mail.com', '0999999999', 'Administrador', TRUE),
('0607080910', 'Maria', 'Lopez', 'maria@mail.com', '0988888888', 'Usuario', TRUE),
('1112131415', 'Carlos', 'Gomez', 'carlos@mail.com', '0977777777', 'Usuario', FALSE),
('1617181920', 'Ana', 'Torres', 'ana@mail.com', '0966666666', 'Administrador', TRUE),
('2122232425', 'Luis', 'Martinez', 'luis@mail.com', '0955555555', 'Usuario', TRUE);
