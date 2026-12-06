# Día 10 · Navegación entre vistas

**Equivale a la semana 10** · Rama: `dia10` · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=10)

## Objetivo

Pasar de una vista a una aplicación: ventana principal con menú, vista de sitios y vista de reservas que **comparten los mismos datos**. Al cierre: **simulacro tipo EP2**.

## Cronograma de la clase

| Módulo | Horario | Actividad |
|---|---|---|
| M15 | 19:01–19:40 | Repaso de TableView y quiz de entrada |
| M16 | 19:41–20:20 | Navegación y datos compartidos (Singleton) |
| — | 20:20–20:30 | Pausa |
| M17 | 20:31–21:10 | Live coding: menú y vista de reservas |
| M18 | 21:11–21:50 | Simulacro EP2 |
| M19 | 21:51–~22:10 | Revisión del simulacro y ticket de salida |

## 1. Ventana principal

`menu-view.fxml` es un `BorderPane`: menú a la izquierda y contenido al centro. `CampingApp` ahora carga el menú.

```java
private void cargarVista(String archivo) {
    FXMLLoader loader = new FXMLLoader(
            MenuController.class.getResource("/cl/duoc/camping/vista/" + archivo));
    Parent vista = loader.load();
    contenedor.setCenter(vista);
}
```

## 2. El problema: cada vista crea su controlador

Cada `loader.load()` crea un controlador **nuevo**. Si la lista de sitios viviera dentro de `SitioController` (como ayer), al volver a la vista se perdería lo agregado, y la vista de reservas no vería los sitios.

## 3. Solución: `DatosCamping` (Singleton)

```java
public class DatosCamping {
    private static DatosCamping instancia;
    private final ObservableList<Sitio> sitios = FXCollections.observableArrayList();
    ...
    private DatosCamping() { cargarDatosDeEjemplo(); }

    public static DatosCamping getInstancia() {
        if (instancia == null) {
            instancia = new DatosCamping();
        }
        return instancia;
    }
}
```

- Constructor `private`: nadie hace `new DatosCamping()`.
- `getInstancia()` siempre devuelve **el mismo** objeto.
- Los controladores lo usan así: `DatosCamping.getInstancia().getSitios()`.

## 4. Vista de reservas

| Control | Uso |
|---|---|
| `ComboBox<Cliente>`, `ComboBox<Sitio>` | `setItems(datos.getClientes())`: se actualizan solos |
| `DatePicker` | Devuelve un `LocalDate` |
| `TableView<Reserva>` | Columnas con lambdas para datos de objetos internos (`getCliente().getNombre()`) |

El controlador reutiliza lo construido en la unidad 1:

- `Reserva` y sus validaciones (día 3).
- `seCruzaCon` para la disponibilidad y `ReservaInvalidaException` (día 5).
- Los nuevos métodos `static` de `Reserva` calculan el **total estimado** antes de reservar.

## 5. Integridad entre vistas

`SitioController.onEliminar()` revisa las reservas compartidas: no se puede eliminar un sitio que tiene reservas.

## Preparación EP2

La EP2 evalúa la unidad 2: transformar un modelo existente en una aplicación JavaFX con FXML, controlador (que reemplaza a la clase gestora), validaciones con `Alert` y `TableView` con `ObservableList`. Practica rehaciendo la vista de sitios desde cero sin mirar el código.

## Ejercicio propuesto

1. Vista "Clientes" con su propia tabla, agregada al menú.
2. En la vista de reservas, filtra los sitios del combo según la cantidad de personas.
3. Muestra en el inicio los ingresos totales.

## Ticket de salida

1. ¿Por qué los datos no pueden vivir dentro de un controlador cuando hay varias vistas?
2. ¿Qué garantiza el constructor `private` del Singleton?
3. ¿Qué clases de la unidad 1 reutilizó la vista de reservas?

---
[← Índice](../README.md) · [Día 9](dia09.md) · [Día 11](dia11.md)
