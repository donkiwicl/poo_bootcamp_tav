# Día 13
## SQL: MySQL y Oracle

Camping Bosque Nativo · DSY1102 Bootcamp TAV

<span class="small">Equivale a la semana 13 · Rama `dia13`</span>

---

## De JSON a base de datos

| JSON | Base de datos |
|---|---|
| un archivo por lista | tablas |
| sin reglas | PK, FK, CHECK |
| todo o nada | consultas |

---

## Del modelo a tablas

| Clase | Tabla | Clave |
|---|---|---|
| Cliente | cliente | rut |
| Sitio + hijas | sitio | codigo |
| Reserva | reserva | id |

---

## Composición → FK

```sql
CREATE TABLE reserva (
    id            INT NOT NULL AUTO_INCREMENT,
    rut_cliente   VARCHAR(12) NOT NULL,
    codigo_sitio  VARCHAR(10) NOT NULL,
    ...
    CONSTRAINT fk_reserva_cliente
        FOREIGN KEY (rut_cliente) REFERENCES cliente (rut)
);
```

---

## Validaciones → CHECK

```sql
CONSTRAINT ck_sitio_capacidad CHECK (capacidad BETWEEN 1 AND 12),
CONSTRAINT ck_reserva_fechas  CHECK (fecha_salida > fecha_entrada)
```

La base se defiende igual que el modelo.

---

## Herencia en una tabla

```sql
CREATE TABLE sitio (
    codigo   VARCHAR(10) NOT NULL,
    tipo     VARCHAR(10) NOT NULL,   -- 'CARPA' / 'CABANA'
    nombre   VARCHAR(80) NOT NULL,
    ...
    tipo_suelo   VARCHAR(10) NULL,   -- solo carpa
    dormitorios  INT NULL,           -- solo cabaña
    ...
);
```

---

## Estrategias

| | Una tabla | Tabla por subclase |
|---|---|---|
| Consultas | 1 | 2 |
| NULL | sí | no |
| Clave única entre tipos | fácil | difícil |

---

## MySQL vs Oracle

| | MySQL | Oracle |
|---|---|---|
| Texto | VARCHAR | VARCHAR2 |
| Booleano | BOOLEAN | NUMBER(1) |
| Autoincremento | AUTO_INCREMENT | IDENTITY |
| Fecha | '2030-01-10' | DATE '2030-01-10' |
| Noches | DATEDIFF | resta |
| '' | '' | NULL |
| Confirmar | auto | COMMIT |

---

## JOIN

```sql
SELECT r.id, c.nombre AS cliente, s.nombre AS sitio,
       r.fecha_entrada, r.fecha_salida
FROM reserva r
JOIN cliente c ON c.rut = r.rut_cliente
JOIN sitio s   ON s.codigo = r.codigo_sitio;
```

---

## Disponibilidad

```sql
SELECT COUNT(*) FROM reserva
WHERE codigo_sitio = 'C-01'
  AND '2030-01-12' < fecha_salida
  AND '2030-01-14' > fecha_entrada;
```

= `Reserva.seCruzaCon`

---

## Scripts

```text
sql/mysql/01_crear.sql   02_datos.sql   03_consultas.sql
sql/oracle/01_crear.sql  02_datos.sql   03_consultas.sql
```

---

## Ticket de salida

1. ¿Composición en tablas?
2. ¿Estrategia de herencia y su desventaja?
3. Dos diferencias MySQL / Oracle
