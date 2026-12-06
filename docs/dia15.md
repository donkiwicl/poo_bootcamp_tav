# Día 15 · Integración JavaFX + DAO

**Equivale a la semana 15** · Rama: `dia15` · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=15)

## Objetivo

Conectar la aplicación JavaFX a la base de datos: los controladores escriben con los DAO y la interfaz refleja lo que quedó guardado. Al cierre: **simulacro tipo EP3**.

## Cronograma de la clase

| Módulo | Horario | Actividad |
|---|---|---|
| M15 | 19:01–19:40 | Repaso de JDBC/DAO y quiz de entrada |
| M16 | 19:41–20:20 | Arquitectura final: vista → controlador → DAO → BD |
| — | 20:20–20:30 | Pausa |
| M17 | 20:31–21:10 | Live coding: `ClienteDAO`, `ReservaDAO` y controladores |
| M18 | 21:11–21:50 | Simulacro EP3 |
| M19 | 21:51–~22:10 | Revisión del simulacro, avance EFT y ticket de salida |

## 1. Arquitectura final

```
 Vista (FXML)
     │ eventos
 Controlador ──────────► Modelo (validaciones)
     │
     ├─► DAO ──JDBC──► MySQL / Oracle      (fuente de verdad)
     │
     └─► DatosCamping (ObservableList)     (copia para la interfaz)
```

## 2. Regla de oro: primero la base de datos, después la interfaz

```java
sitioDAO.insertar(nuevo);   // 1. si falla, lanza SQLException y no sigue
sitios.add(nuevo);          // 2. solo si se guardó
```

Así la tabla nunca muestra algo que no está guardado.

| Operación | Sitios | Reservas | Clientes |
|---|---|---|---|
| Leer | `DatosCamping.recargar()` → `SitioDAO.listar()` | `ReservaDAO.listar(clientes, sitios)` | `ClienteDAO.listar()` |
| Crear | `SitioDAO.insertar` | `ReservaDAO.insertar` (devuelve id) | `ClienteDAO.insertar` |
| Actualizar | `SitioDAO.actualizar` | — | — |
| Eliminar | `SitioDAO.eliminar` | `ReservaDAO.eliminar` | — |

## 3. Nuevos DAO

**`ClienteDAO`**: mismo patrón que `SitioDAO`. En Oracle un teléfono vacío vuelve como `NULL`; `setTelefono` ya lo acepta.

**`ReservaDAO`**:

- La tabla guarda `rut_cliente` y `codigo_sitio`. `listar(clientes, sitios)` reconstruye las referencias con los objetos ya cargados (igual que hicimos con JSON).
- `LocalDate` ↔ `java.sql.Date`: `Date.valueOf(fecha)` y `rs.getDate(...).toLocalDate()`.
- El id lo genera la base de datos:

```java
PreparedStatement ps = cn.prepareStatement(SQL_INSERTAR, new String[]{"id"});
ps.executeUpdate();
ResultSet claves = ps.getGeneratedKeys();
claves.next();
int id = claves.getInt(1);
```

- `estaDisponible(...)` usa la consulta de cruces del día 13.

## 4. Crear una reserva paso a paso

1. Validar selección y fechas → `ReservaInvalidaException`.
2. Disponibilidad en la BD → `ReservaInvalidaException`.
3. Validar con el modelo creando una reserva temporal → `IllegalArgumentException` traducida.
4. Insertar → id generado.
5. Crear la reserva con el id real y agregarla a la lista.

## 5. Menú

- **Recargar BD**: vuelve a leer todo (útil si alguien cambió datos desde SQL Developer o Workbench).
- **Exportar JSON**: respaldo en `data/` con `ArchivoJson` del día 12.
- Si la conexión falla al abrir, se muestra el error y cómo revisarlo.

## 6. MySQL u Oracle

Se cambia solo `motor=` en `db.properties`. El mismo código funciona con ambos porque:

- El SQL de los DAO es estándar.
- Los booleanos viajan como `1`/`0`.
- El id generado se pide por nombre de columna.

## Preparación EP3

La EP3 evalúa la unidad 3: migrar la persistencia de un caso a base de datos con scripts SQL, DAO con JDBC e integración con el controlador JavaFX. Repasa en orden: script → `ConexionBD` → DAO con `listar` e `insertar` → controlador.

## Ejercicio propuesto

1. Agrega `actualizar` y `eliminar` a `ClienteDAO` y una vista de clientes.
2. Muestra en el inicio los ingresos del mes calculados con SQL (`SUM`).
3. Lleva tu caso del EFT al mismo punto: un DAO funcionando con su vista.

## Ticket de salida

1. ¿Por qué se escribe primero en la base de datos y después en la lista?
2. ¿Cómo se obtiene el id que generó la base de datos?
3. ¿Qué hay que cambiar para pasar de MySQL a Oracle?

---
[← Índice](../README.md) · [Día 14](dia14.md) · [Día 16](dia16.md)
