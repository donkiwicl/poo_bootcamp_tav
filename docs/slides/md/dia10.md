# Día 10
## Navegación entre vistas

Camping Bosque Nativo · DSY1102 Bootcamp TAV

<span class="small">Equivale a la semana 10 · Rama `dia10`</span>

---

## Hoy la app crece

```text
┌────────────┬──────────────────────┐
│ Inicio     │                      │
│ Sitios     │   vista cargada      │
│ Reservas   │   en el centro       │
│ Salir      │                      │
└────────────┴──────────────────────┘
```

---

## Cargar una vista

```java
private void cargarVista(String archivo) {
    FXMLLoader loader = new FXMLLoader(MenuController.class.getResource(
            "/cl/duoc/camping/vista/" + archivo));
    Parent vista = loader.load();
    contenedor.setCenter(vista);
}
```

---

## El problema

Cada `load()` crea un **controlador nuevo**.

- Datos dentro del controlador → se pierden al volver
- Reservas no ve los sitios

---

## Singleton

```java
public class DatosCamping {
    private static DatosCamping instancia;

    private DatosCamping() { ... }   // nadie hace new

    public static DatosCamping getInstancia() {
        if (instancia == null) {
            instancia = new DatosCamping();
        }
        return instancia;
    }
}
```

---

## Todos comparten

```java
// SitioController
private final ObservableList<Sitio> sitios =
        DatosCamping.getInstancia().getSitios();

// ReservaController
cbSitio.setItems(datos.getSitios());
cbCliente.setItems(datos.getClientes());
```

---

## Vista de reservas

| Control | Uso |
|---|---|
| ComboBox<Cliente> | elegir cliente |
| ComboBox<Sitio> | elegir sitio |
| DatePicker | LocalDate |
| TableView<Reserva> | listado |

---

## Columnas de objetos internos

```java
colCliente.setCellValueFactory(f ->
    new SimpleStringProperty(f.getValue().getCliente().getNombre()));

colTotal.setCellValueFactory(f ->
    new SimpleIntegerProperty(f.getValue().calcularTotal()).asObject());
```

---

## Reutilizamos la unidad 1

- `Reserva` y sus validaciones
- `seCruzaCon` → disponibilidad
- `ReservaInvalidaException`

```java
try {
    Reserva r = crearReserva(...);
} catch (ReservaInvalidaException e) {
    mostrarAlerta(ERROR, "No se pudo reservar", e.getMessage());
}
```

---

## Simulacro EP2

- Modelo dado → aplicación JavaFX
- FXML + controlador (reemplaza la gestora)
- Validaciones con Alert
- TableView + ObservableList

---

## Ticket de salida

1. ¿Por qué no guardar los datos en el controlador?
2. ¿Qué garantiza el constructor private?
3. ¿Qué reutilizó la vista de reservas?
