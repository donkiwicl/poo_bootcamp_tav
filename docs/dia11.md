# Día 11 · EP2 + retro

**Equivale a la semana 11** · Rama: `dia11` (mismo código que `dia10`) · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=11)

## Cronograma de la clase

| Módulo | Horario | Actividad |
|---|---|---|
| M15–M17 | 19:01–21:00 | **EP2** (120 minutos continuos) |
| — | 21:00–21:10 | Pausa |
| M18–M19 | 21:10–~22:10 | Corrección y retro |

## Indicaciones para la prueba

- Antes de abrir Scene Builder, revisa que el proyecto base compile y que JavaFX arranque (`mvn javafx:run`).
- Primero la vista mínima (un campo, un botón, un `Label`) conectada al controlador. Después crece.
- Revisa que cada `fx:id` tenga su atributo `@FXML` con **el mismo nombre** y el mismo tipo.
- `PropertyValueFactory("x")` necesita un `getX()` en el modelo.
- Entrega lo que compile y abra. Una ventana que no carga no se puede revisar.

### Distribución sugerida del tiempo

| Minutos | Tarea |
|---|---|
| 0–10 | Leer, identificar modelo y lo que pide la vista |
| 10–40 | FXML con el formulario y la tabla |
| 40–80 | Controlador: `initialize`, columnas, agregar |
| 80–105 | Validaciones con `Alert`, eliminar / actualizar |
| 105–120 | Probar, comprimir y entregar |

## Retro: lo que más se repite

| Error frecuente | Cómo se ve en el caso |
|---|---|
| `fx:id` y atributo con nombres distintos → `NullPointerException` | Día 7: mismo nombre exacto |
| Ruta del FXML mal escrita → `Location is not set` | Día 7: `getResource("/cl/duoc/camping/vista/...")` |
| Columna vacía en la tabla | Día 9: `PropertyValueFactory` ↔ getter |
| Lista que no se refleja en la tabla | Día 9: `ObservableList` + `setItems` |
| Edición que no se ve | Día 9: `tablaSitios.refresh()` |
| Validaciones duplicadas en el controlador | Día 8: el modelo valida, el controlador captura y muestra |
| La app se cae con letras en un campo numérico | Día 8: `NumberFormatException` antes que `IllegalArgumentException` |

## Autoevaluación con la rúbrica

Igual que en la EP1: nivel por criterio (100, 80, 60, 30, 0), qué faltó para subir y tus dos criterios más bajos.

## Qué viene

Unidad 3: los datos sobreviven al cierre de la aplicación. Primero en archivos JSON (día 12), después en una base de datos MySQL u Oracle (días 13 a 15). El día 12 también se lanza el **EFT en parejas**.

---
[← Índice](../README.md) · [Día 10](dia10.md) · [Día 12](dia12.md)
