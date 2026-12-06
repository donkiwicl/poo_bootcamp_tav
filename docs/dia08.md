# Día 8 · MVC: controlador y validaciones

**Equivale a la semana 8** · Rama: `dia08` · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=08)

## Objetivo

Ordenar la aplicación con el patrón MVC: el modelo no cambia, la vista es el FXML y el **controlador asume el trabajo que hacía la clase gestora** con los sitios. Las validaciones se informan con `Alert`.

## Cronograma de la clase

| Módulo | Horario | Actividad |
|---|---|---|
| M15 | 19:01–19:40 | Repaso de FXML y quiz de entrada |
| M16 | 19:41–20:20 | MVC: quién hace qué |
| — | 20:20–20:30 | Pausa |
| M17 | 20:31–21:10 | Live coding: `SitioController` reemplaza a `GestorCamping` |
| M18 | 21:11–21:50 | Taller: alertas y confirmación al eliminar |
| M19 | 21:51–~22:10 | Commit y ticket de salida |

## 1. MVC

| Capa | En el caso | Responsabilidad |
|---|---|---|
| **Modelo** | `Sitio`, `SitioCarpa`, `Cabana`, `Cliente`, `Reserva` | Datos y reglas del negocio |
| **Vista** | `sitios-view.fxml` | Qué ve el usuario |
| **Controlador** | `SitioController` | Recibe eventos, usa el modelo, actualiza la vista |

## 2. Qué cambió respecto de la unidad 1

- Se eliminaron `Main` (consola) y `GestorCamping`. Siguen disponibles en las ramas `dia03` a `dia06`.
- `SitioController` ahora tiene la `ArrayList<Sitio>` y las reglas de la colección: buscar por código, evitar duplicados, eliminar.
- El modelo **no se tocó**.

| Antes (`GestorCamping`) | Ahora (`SitioController`) |
|---|---|
| `agregarSitio(Sitio)` | `onAgregar()` |
| `buscarSitio(String)` | `buscarSitio(String)` (privado) |
| `eliminarSitio(String)` | `onEliminar()` con confirmación |
| `listarSitios()` + `println` | `refrescarListado()` en un `TextArea` |

## 3. Tres niveles de validación

```java
// 1. Vista: campos vacíos y números
if (txtCodigo.getText().isBlank()) { ... }
Integer.parseInt(txtCapacidad.getText().trim());

// 2. Modelo: los setters de siempre
new SitioCarpa(...)   // lanza IllegalArgumentException

// 3. Colección: código repetido
if (buscarSitio(nuevo.getCodigo()) != null) { ... }
```

## 4. `Alert`

```java
Alert alerta = new Alert(Alert.AlertType.ERROR);
alerta.setTitle("No se pudo agregar");
alerta.setHeaderText(null);
alerta.setContentText(e.getMessage());
alerta.showAndWait();
```

Tipos: `INFORMATION`, `WARNING`, `ERROR`, `CONFIRMATION`.

Confirmación antes de eliminar:

```java
Optional<ButtonType> r = confirmar.showAndWait();
if (r.isPresent() && r.get() == ButtonType.OK) { sitios.remove(s); }
```

## 5. Orden de los `catch`

`NumberFormatException` es hija de `IllegalArgumentException`: el `catch` de la hija va **primero**, si no, el compilador reclama que es inalcanzable.

## 6. `BorderPane`

La vista usa `BorderPane`: formulario a la izquierda (`left`), listado al centro (`center`), título arriba (`top`).

## 7. Un problema para mañana

Cada vez que cambia la lista hay que llamar a `refrescarListado()` a mano. Si se nos olvida, la vista muestra datos viejos. Mañana: `ObservableList` y `TableView`, que se actualizan solas.

## Ejercicio propuesto

1. Valida en la vista que la tarifa no supere $200.000 y avisa con `WARNING`.
2. Agrega un botón "Ver detalle" que muestre en un `Alert` la tarifa con electricidad del sitio indicado.
3. Muestra en `lblTotal` cuántas carpas y cuántas cabañas hay.

## Ticket de salida

1. ¿Qué capa del MVC cambió hoy y cuál no?
2. ¿Por qué `NumberFormatException` se captura antes que `IllegalArgumentException`?
3. ¿Qué problema tiene `refrescarListado()`?

---
[← Índice](../README.md) · [Día 7](dia07.md) · [Día 9](dia09.md)
