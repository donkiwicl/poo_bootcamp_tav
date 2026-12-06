-- =====================================================================
-- Datos de ejemplo · MySQL
-- =====================================================================
USE camping_bosque_nativo;

INSERT INTO cliente (rut, nombre, email, telefono) VALUES
    ('12.345.678-5', 'Ana Pérez', 'ana@correo.cl', '+56 9 1234 5678'),
    ('9.876.543-3', 'Benjamín Soto', 'bsoto@correo.cl', '');

INSERT INTO sitio (codigo, tipo, nombre, capacidad, tarifa_base_noche, tipo_suelo, con_sombra, con_enchufe, dormitorios, con_cocina) VALUES
    ('C-01', 'CARPA',  'Sitio junto al estero',  4, 18000, 'pasto',  FALSE, FALSE, NULL, NULL),
    ('C-02', 'CARPA',  'Sitio bajo los coigües', 6, 22000, 'tierra', TRUE,  TRUE,  NULL, NULL),
    ('C-03', 'CARPA',  'Sitio de la playa',      3, 16000, 'arena',  FALSE, TRUE,  NULL, NULL),
    ('K-01', 'CABANA', 'Los Arrayanes',          5, 45000, NULL,     NULL,  NULL,  2,    TRUE),
    ('K-02', 'CABANA', 'El Maitén',              2, 35000, NULL,     NULL,  NULL,  1,    FALSE);

INSERT INTO reserva (rut_cliente, codigo_sitio, fecha_entrada, fecha_salida, personas) VALUES
    ('12.345.678-5', 'C-01', '2030-01-10', '2030-01-13', 3),
    ('9.876.543-3',  'K-01', '2030-02-01', '2030-02-04', 4);
