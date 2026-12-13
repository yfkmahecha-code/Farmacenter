-- Base de Datos: farmacenter_db (20 medicamentos, alerta de vencimiento y stock agotado)
-- Aprendiz: Yecid Fernando Mahecha Ibáñez

DROP DATABASE IF EXISTS farmacenter_db;
CREATE DATABASE farmacenter_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE farmacenter_db;

CREATE TABLE rol (
    id_rol INT AUTO_INCREMENT PRIMARY KEY,
    nombre_rol VARCHAR(50) NOT NULL
);

CREATE TABLE usuario (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    id_rol INT NOT NULL,
    FOREIGN KEY (id_rol) REFERENCES rol(id_rol)
);

CREATE TABLE categoria (
    id_categoria INT AUTO_INCREMENT PRIMARY KEY,
    nombre_categoria VARCHAR(100) NOT NULL
);

CREATE TABLE medicamento (
    id_medicamento INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    descripcion VARCHAR(255),
    precio DECIMAL(10, 2) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    id_categoria INT NOT NULL,
    FOREIGN KEY (id_categoria) REFERENCES categoria(id_categoria)
);

CREATE TABLE lote (
    id_lote INT AUTO_INCREMENT PRIMARY KEY,
    codigo_lote VARCHAR(50) NOT NULL UNIQUE,
    fecha_vencimiento DATE NOT NULL,
    cantidad INT NOT NULL,
    id_medicamento INT NOT NULL,
    FOREIGN KEY (id_medicamento) REFERENCES medicamento(id_medicamento)
);

CREATE TABLE cliente (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    documento VARCHAR(30) NOT NULL UNIQUE,
    nombre VARCHAR(120) NOT NULL,
    telefono VARCHAR(30)
);

CREATE TABLE venta (
    id_venta INT AUTO_INCREMENT PRIMARY KEY,
    fecha_venta DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    total DECIMAL(10, 2) NOT NULL,
    id_usuario INT NOT NULL,
    id_cliente INT NOT NULL,
    FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario),
    FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente)
);

CREATE TABLE venta_medicamento (
    id_detalle INT AUTO_INCREMENT PRIMARY KEY,
    id_venta INT NOT NULL,
    id_medicamento INT NOT NULL,
    cantidad INT NOT NULL,
    subtotal DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (id_venta) REFERENCES venta(id_venta),
    FOREIGN KEY (id_medicamento) REFERENCES medicamento(id_medicamento)
);

INSERT INTO rol (nombre_rol) VALUES ('Administrador'), ('Farmacéutico');

INSERT INTO usuario (nombre, apellido, email, password, id_rol) VALUES
('Administrador', 'Farmacenter', 'admin@farmacenter.com', 'Admin123*', 1),
('Yecid', 'Mahecha', 'yecid@farmacenter.com', 'Yecid123*', 1),
('Laura', 'Gómez', 'laura@farmacenter.com', 'Laura123*', 2);

INSERT INTO categoria (nombre_categoria) VALUES
('Analgésicos'),
('Antibióticos'),
('Antigripales'),
('Vitaminas y Suplementos'),
('Gastrointestinales'),
('Antialérgicos'),
('Cardiovasculares y Metabólicos');

INSERT INTO medicamento (nombre, descripcion, precio, stock, id_categoria) VALUES
('Acetaminofén 500mg', 'Caja x 20 tabletas - Analgésico y antipirético', 4500.00, 120, 1),
('Ibuprofeno 400mg', 'Caja x 30 cápsulas blandas - Antiinflamatorio', 8200.00, 85, 1),
('Amoxicilina 500mg', 'Caja x 21 cápsulas - Antibiótico de amplio espectro', 14500.00, 50, 2),
('Noxpirin Plus', 'Caja x 12 cápsulas - Alivio síntomas de gripa', 11000.00, 95, 3),
('Vitamina C 1000mg + Zinc', 'Tubo x 10 tabletas efervescentes', 16800.00, 60, 4),
('Loratadina 10mg', 'Caja x 10 tabletas - Antihistamínico oral', 6400.00, 75, 6),
('Omeprazol 20mg', 'Caja x 14 cápsulas - Protector gástrico (Agotado)', 9500.00, 0, 5),
('Losartán 50mg', 'Caja x 30 tabletas recubiertas - Control de presión', 15200.00, 65, 7),
('Dolex Gripa', 'Caja x 24 tabletas - Congestión y malestar general', 12400.00, 110, 3),
('Azitromicina 500mg', 'Caja x 3 tabletas - Antibiótico macrólido', 22500.00, 45, 2),
('Cetirizina 10mg', 'Caja x 10 tabletas - Alivio de alergias', 7800.00, 80, 6),
('Naproxeno 250mg', 'Caja x 20 tabletas - Analgésico y antiinflamatorio', 9100.00, 55, 1),
('Metformina 850mg', 'Caja x 30 tabletas - Control metabólico', 11800.00, 40, 7),
('Salbutamol 100mcg', 'Inhalador x 200 dosis - Broncodilatador', 24000.00, 70, 3),
('Complejo B Forte', 'Caja x 30 tabletas recubiertas - Suplemento vitamínico', 13500.00, 90, 4),
('Diclofenaco 50mg', 'Caja x 20 grageas - Antiinflamatorio no esteroideo', 7200.00, 35, 1),
('Atorvastatina 20mg', 'Caja x 30 tabletas - Cuidado cardiovascular', 18900.00, 50, 7),
('Bismuto Subsalicilato', 'Frasco x 150 mL - Malestar estomacal y diarrea', 15600.00, 45, 5),
('Vitamina D3 2000 UI', 'Frasco x 60 cápsulas blandas - Suplemento nutricional', 26500.00, 60, 4),
('Cefalexina 500mg', 'Caja x 10 cápsulas - Antibiótico cefalosporina', 13900.00, 30, 2);

-- Solo 1 medicamento próximo a vencer: Amoxicilina 500mg (id_medicamento = 3, vence 2026-12-28)
INSERT INTO lote (codigo_lote, fecha_vencimiento, cantidad, id_medicamento) VALUES
('LOT-AC500-01', '2027-08-15', 120, 1),
('LOT-IB400-02', '2027-05-20', 85, 2),
('LOT-AM500-03', '2026-12-28', 50, 3),
('LOT-NX001-04', '2027-11-10', 95, 4),
('LOT-VC100-05', '2028-02-28', 60, 5),
('LOT-LR010-06', '2027-09-12', 75, 6),
('LOT-OM020-07', '2027-07-01', 0, 7),
('LOT-LS050-08', '2028-01-18', 65, 8),
('LOT-DG024-09', '2027-06-22', 110, 9),
('LOT-AZ500-10', '2027-10-05', 45, 10),
('LOT-CT010-11', '2027-08-30', 80, 11),
('LOT-NP250-12', '2027-04-14', 55, 12),
('LOT-MT850-13', '2028-03-10', 40, 13),
('LOT-SB100-14', '2027-09-25', 70, 14),
('LOT-CB030-15', '2028-04-02', 90, 15),
('LOT-DC050-16', '2027-05-11', 35, 16),
('LOT-AT020-17', '2028-01-29', 50, 17),
('LOT-BS150-18', '2027-07-19', 45, 18),
('LOT-VD200-19', '2028-05-15', 60, 19),
('LOT-CF500-20', '2027-03-20', 30, 20);

INSERT INTO cliente (documento, nombre, telefono) VALUES
('1020304050', 'Cliente General', '3001234567'),
('80123456', 'Carlos Mendoza', '3109876543');
