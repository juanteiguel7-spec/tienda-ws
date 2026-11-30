-- ============================================================
--  Solemne 3 - Programacion Avanzada (ICIF F003) - USS
--  Base de datos de la TIENDA: 3 tablas
--  Ejecutar completo en MySQL Workbench (File > Open SQL Script > rayo).
--  Volver a ejecutarlo deja los datos en su estado inicial.
-- ============================================================

DROP DATABASE IF EXISTS tienda;
CREATE DATABASE tienda CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE tienda;

CREATE TABLE categoria (
  id     INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(60) NOT NULL
);

CREATE TABLE producto (
  id           INT AUTO_INCREMENT PRIMARY KEY,
  nombre       VARCHAR(120) NOT NULL,
  precio       INT NOT NULL,
  stock        INT NOT NULL,
  id_categoria INT NOT NULL,
  CONSTRAINT fk_producto_categoria FOREIGN KEY (id_categoria) REFERENCES categoria(id)
);

CREATE TABLE venta (
  id          INT AUTO_INCREMENT PRIMARY KEY,
  id_producto INT NOT NULL,
  cantidad    INT NOT NULL,
  fecha       DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_venta_producto FOREIGN KEY (id_producto) REFERENCES producto(id)
);

INSERT INTO categoria (nombre) VALUES
  ('Bebidas'), ('Snacks'), ('Lacteos');

INSERT INTO producto (nombre, precio, stock, id_categoria) VALUES
  ('Agua mineral 500 cc',  800, 50, 1),
  ('Jugo de naranja 1 L', 1990, 20, 1),
  ('Papas fritas',        1290, 30, 2),
  ('Galletas de avena',   1590,  0, 2),
  ('Leche entera 1 L',    1150, 40, 3),
  ('Yogur natural',        590, 15, 3);
