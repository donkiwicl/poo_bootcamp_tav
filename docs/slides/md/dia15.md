# Día 15
## Integración JavaFX + DAO

Camping Bosque Nativo · DSY1102 Bootcamp TAV

<span class="small">Equivale a la semana 15 · Rama `dia15`</span>

---

## Arquitectura final

```text
 Vista (FXML)
     │
 Controlador ──────► Modelo (valida)
     │
     ├─► DAO ─JDBC─► MySQL / Oracle   ← fuente de verdad
     │
     └─► DatosCamping (ObservableList) ← copia para la vista
```

---

## Regla de oro

```java
sitioDAO.insertar(nuevo);   // 1. BD (si falla, se detiene)
sitios.add(nuevo);          // 2. interfaz
```

La tabla nunca muestra algo que no está guardado.

---

## CRUD con DAO

| | Sitios | Reservas | Clientes |
|---|---|---|---|
| R | listar | listar(clientes, sitios) | listar |
| C | insertar | insertar → id | insertar |
| U | actualizar | | |
| D | eliminar | eliminar | |

---

## Fechas

```java
ps.setDate(3, Date.valueOf(entrada));          // LocalDate → SQL
LocalDate f = rs.getDate("fecha_entrada").toLocalDate();  // SQL → LocalDate
```

---

## Id generado por la BD

```java
PreparedStatement ps = cn.prepareStatement(SQL_INSERTAR, new String[]{"id"});
ps.executeUpdate();
try (ResultSet claves = ps.getGeneratedKeys()) {
    claves.next();
    return claves.getInt(1);
}
```

---

## Reservar paso a paso

1. Selección y fechas
2. Disponibilidad (SQL)
3. Validar con el modelo
4. Insertar → id
5. Agregar a la lista con el id real

---

## Disponibilidad en SQL

```java
"SELECT COUNT(*) FROM reserva " +
"WHERE codigo_sitio = ? AND ? < fecha_salida AND ? > fecha_entrada"
```

= consulta del día 13 = `seCruzaCon` del día 5

---

## Menú

- **Recargar BD**
- **Exportar JSON** (respaldo, día 12)
- Error de conexión → aviso al abrir

---

## MySQL ↔ Oracle

```properties
motor=oracle
```

Nada más.

---

## Simulacro EP3

1. Script SQL
2. ConexionBD
3. DAO: listar + insertar
4. Controlador usa el DAO

---

## Ticket de salida

1. ¿Por qué primero la BD?
2. ¿Cómo se obtiene el id generado?
3. ¿Qué cambia para usar Oracle?
