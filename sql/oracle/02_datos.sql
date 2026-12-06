-- =====================================================================
-- Datos de ejemplo · Oracle
-- =====================================================================

INSERT INTO cliente (rut, nombre, email, telefono) VALUES ('12.345.678-5', 'Ana Pérez', 'ana@correo.cl', '+56 9 1234 5678');
INSERT INTO cliente (rut, nombre, email, telefono) VALUES ('9.876.543-3', 'Benjamín Soto', 'bsoto@correo.cl', NULL);

INSERT INTO sitio (codigo, tipo, nombre, capacidad, tarifa_base_noche, tipo_suelo, con_sombra, con_enchufe)
VALUES ('C-01', 'CARPA', 'Sitio junto al estero', 4, 18000, 'pasto', 0, 0);
INSERT INTO sitio (codigo, tipo, nombre, capacidad, tarifa_base_noche, tipo_suelo, con_sombra, con_enchufe)
VALUES ('C-02', 'CARPA', 'Sitio bajo los coigües', 6, 22000, 'tierra', 1, 1);
INSERT INTO sitio (codigo, tipo, nombre, capacidad, tarifa_base_noche, tipo_suelo, con_sombra, con_enchufe)
VALUES ('C-03', 'CARPA', 'Sitio de la playa', 3, 16000, 'arena', 0, 1);
INSERT INTO sitio (codigo, tipo, nombre, capacidad, tarifa_base_noche, dormitorios, con_cocina)
VALUES ('K-01', 'CABANA', 'Los Arrayanes', 5, 45000, 2, 1);
INSERT INTO sitio (codigo, tipo, nombre, capacidad, tarifa_base_noche, dormitorios, con_cocina)
VALUES ('K-02', 'CABANA', 'El Maitén', 2, 35000, 1, 0);

INSERT INTO reserva (rut_cliente, codigo_sitio, fecha_entrada, fecha_salida, personas)
VALUES ('12.345.678-5', 'C-01', DATE '2030-01-10', DATE '2030-01-13', 3);
INSERT INTO reserva (rut_cliente, codigo_sitio, fecha_entrada, fecha_salida, personas)
VALUES ('9.876.543-3', 'K-01', DATE '2030-02-01', DATE '2030-02-04', 4);

COMMIT;
