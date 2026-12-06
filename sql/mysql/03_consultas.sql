-- =====================================================================
-- Consultas CRUD de práctica · MySQL
-- Son las mismas que usarán los DAO (días 14 y 15).
-- =====================================================================
USE camping_bosque_nativo;

-- READ: todos los sitios
SELECT * FROM sitio ORDER BY codigo;

-- READ: solo las cabañas
SELECT codigo, nombre, dormitorios, con_cocina FROM sitio WHERE tipo = 'CABANA';

-- READ: un sitio por su clave
SELECT * FROM sitio WHERE codigo = 'C-02';

-- CREATE
INSERT INTO sitio (codigo, tipo, nombre, capacidad, tarifa_base_noche, tipo_suelo, con_sombra, con_enchufe)
VALUES ('C-04', 'CARPA', 'Sitio del mirador', 4, 20000, 'pasto', TRUE, FALSE);

-- UPDATE
UPDATE sitio SET tarifa_base_noche = 21000, con_enchufe = TRUE WHERE codigo = 'C-04';

-- DELETE (solo si no tiene reservas; si tiene, la FK lo impide)
DELETE FROM sitio WHERE codigo = 'C-04';

-- JOIN: reservas con nombre del cliente y del sitio
SELECT r.id, c.nombre AS cliente, s.codigo, s.nombre AS sitio,
       r.fecha_entrada, r.fecha_salida, DATEDIFF(r.fecha_salida, r.fecha_entrada) AS noches, r.personas
FROM reserva r
JOIN cliente c ON c.rut = r.rut_cliente
JOIN sitio s   ON s.codigo = r.codigo_sitio
ORDER BY r.fecha_entrada;

-- DISPONIBILIDAD: ¿hay reservas de C-01 que se crucen con el 12 al 14 de enero?
-- (la misma lógica de Reserva.seCruzaCon)
SELECT COUNT(*) AS cruces
FROM reserva
WHERE codigo_sitio = 'C-01'
  AND '2030-01-12' < fecha_salida
  AND '2030-01-14' > fecha_entrada;

-- AGREGACIÓN: cantidad de reservas por sitio
SELECT s.codigo, s.nombre, COUNT(r.id) AS reservas
FROM sitio s
LEFT JOIN reserva r ON r.codigo_sitio = s.codigo
GROUP BY s.codigo, s.nombre
ORDER BY reservas DESC;
