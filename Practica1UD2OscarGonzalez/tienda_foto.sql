CREATE DATABASE IF NOT EXISTS tienda_foto CHARACTER SET utf8mb4;
--
USE tienda_foto;
--
CREATE TABLE IF NOT EXISTS producto (
  id INT AUTO_INCREMENT PRIMARY KEY,
  referencia VARCHAR(30) NOT NULL UNIQUE,
  tipo ENUM('ACCESORIO','CAMARA','ILUMINACION','OBJETIVO') NOT NULL,
  nombre VARCHAR(100) NOT NULL,
  marca VARCHAR(50) NOT NULL,
  descripcion TEXT,
  precio DOUBLE NOT NULL,
  iva DOUBLE NOT NULL DEFAULT 21,
  stock INT NOT NULL DEFAULT 0,
  stock_minimo INT NOT NULL DEFAULT 2,
  fecha_creacion DATE,
  activo BOOLEAN NOT NULL DEFAULT TRUE,

  categoria VARCHAR(50),
  material_principal VARCHAR(50),
  peso_soportado_kg DOUBLE,

  tipo_sensor VARCHAR(30),
  resolucion_mpx DOUBLE,
  es_sin_espejo BOOLEAN,
  resolucion_max_video VARCHAR(20),

  tipo_luz VARCHAR(30),
  watios INT,
  temperatura_color INT,

  alcance_lente VARCHAR(30),
  apertura_max VARCHAR(10),
  tipo_montura VARCHAR(30),
  tiene_estabilizador BOOLEAN
);
--
CREATE TABLE IF NOT EXISTS cliente (
  id INT AUTO_INCREMENT PRIMARY KEY,
  dni VARCHAR(15) NOT NULL UNIQUE,
  nombre VARCHAR(50) NOT NULL,
  apellidos VARCHAR(100),
  email VARCHAR(100) UNIQUE,
  telefono VARCHAR(20),
  direccion VARCHAR(150),
  ciudad VARCHAR(50),
  codigo_postal VARCHAR(10),
  fecha_alta DATE
);
--
CREATE TABLE IF NOT EXISTS pedido (
  id INT AUTO_INCREMENT PRIMARY KEY,
  id_cliente INT NOT NULL,
  fecha DATETIME DEFAULT CURRENT_TIMESTAMP,
  metodo_pago ENUM('EFECTIVO','TARJETA','TRANSFERENCIA') NOT NULL,
  estado ENUM('PENDIENTE','PAGADO','ENVIADO','CANCELADO') NOT NULL DEFAULT 'PENDIENTE',
  total DOUBLE NOT NULL DEFAULT 0,
  FOREIGN KEY (id_cliente) REFERENCES cliente(id)
);
--
CREATE TABLE IF NOT EXISTS linea_pedido (
  id INT AUTO_INCREMENT PRIMARY KEY,
  id_pedido INT NOT NULL,
  id_producto INT NOT NULL,
  cantidad INT NOT NULL,
  precio_unitario DOUBLE NOT NULL,
  iva DOUBLE NOT NULL,
  FOREIGN KEY (id_pedido) REFERENCES pedido(id) ON DELETE CASCADE,
  FOREIGN KEY (id_producto) REFERENCES producto(id)
);
--
DROP FUNCTION IF EXISTS total_pedido;
DELIMITER $$
CREATE FUNCTION total_pedido(p_id INT) RETURNS DOUBLE
READS SQL DATA
BEGIN
  DECLARE v_total DOUBLE;
  SELECT SUM(cantidad * precio_unitario * (1 + iva / 100))
    INTO v_total FROM linea_pedido WHERE id_pedido = p_id;
  RETURN ROUND(v_total, 2);
END$$
DELIMITER ;
