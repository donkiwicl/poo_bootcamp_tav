# Día 16 · EP3 + retro y avance EFT

**Equivale a la semana 16** · Rama: `dia16` (mismo código que `dia15`) · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=16)

## Cronograma de la clase

| Módulo | Horario | Actividad |
|---|---|---|
| M15–M17 | 19:01–21:00 | **EP3** (120 minutos continuos) |
| — | 21:00–21:10 | Pausa |
| M18–M19 | 21:10–~22:10 | Retro y revisión de avance del EFT por pareja |

## Indicaciones para la prueba

- **Antes de empezar**: motor encendido, script del proyecto base ejecutado y `db.properties` con tu usuario y clave. Prueba la conexión con una clase de prueba como `PruebaSitioDAO`.
- Trabaja de abajo hacia arriba: tabla → `ConexionBD` → DAO → controlador.
- Prueba cada método del DAO por consola antes de conectarlo a la vista.
- Usa siempre `PreparedStatement` con `?`.
- Entrega el proyecto **y** el script SQL.

### Distribución sugerida del tiempo

| Minutos | Tarea |
|---|---|
| 0–10 | Leer, revisar el modelo y el proyecto base |
| 10–30 | Script SQL (tabla, claves, `CHECK`, datos de prueba) |
| 30–45 | `ConexionBD` y prueba de conexión |
| 45–85 | DAO: `listar`, `insertar`, y lo que pida el enunciado |
| 85–110 | Controlador usando el DAO |
| 110–120 | Probar, comprimir y entregar |

## Retro: lo que más se repite

| Error frecuente | Cómo se ve en el caso |
|---|---|
| SQL concatenado con `+` | Día 14: `?` y `setString` |
| Conexiones que no se cierran | Día 14: `try-with-resources` |
| Columna mal escrita en `rs.getString("...")` | Día 14: mismo nombre que en el `CREATE TABLE` |
| `executeQuery` en un `INSERT` | Día 14: `executeUpdate` |
| Lista actualizada aunque la BD falló | Día 15: primero la BD, después la lista |
| `LocalDate` pasado como texto | Día 15: `Date.valueOf(fecha)` |
| Olvidar `COMMIT` al cargar datos en Oracle desde SQL Developer | Día 13 |

## Avance EFT (M18–M19)

Cada pareja muestra en 5 minutos:

1. El modelo: clase abstracta, subclases e interfaz.
2. Una vista funcionando.
3. El script SQL y al menos un DAO conectado.
4. El repositorio con commits de ambos integrantes.

Recibe una indicación concreta de qué priorizar antes de la entrega del sábado de la semana del día 17 a las 11:59.

---
[← Índice](../README.md) · [Día 15](dia15.md) · [Día 17](dia17.md)
