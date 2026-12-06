# Día 8
## MVC: controlador y validaciones

Camping Bosque Nativo · DSY1102 Bootcamp TAV

<span class="small">Equivale a la semana 8 · Rama `dia08`</span>

---

## MVC

| Capa | En el caso |
|---|---|
| Modelo | Sitio, SitioCarpa, Cabana, Cliente, Reserva |
| Vista | sitios-view.fxml |
| Controlador | SitioController |

---

## El controlador reemplaza al gestor

| GestorCamping | SitioController |
|---|---|
| agregarSitio | onAgregar |
| buscarSitio | buscarSitio |
| eliminarSitio | onEliminar + confirmación |
| listarSitios + println | refrescarListado |

El **modelo no cambió**.

---

## Los datos viven en el controlador

```java
public class SitioController {
    @FXML private TextField txtCodigo;
    ...
    private final ArrayList<Sitio> sitios = new ArrayList<>();
}
```

---

## Tres niveles de validación

1. **Vista**: campos vacíos, números
2. **Modelo**: setters → `IllegalArgumentException`
3. **Colección**: código repetido

---

## Validar en la vista

```java
if (txtCodigo.getText().isBlank() || txtNombre.getText().isBlank()) {
    mostrarAlerta(Alert.AlertType.WARNING, "Campos obligatorios",
                  "Complete código, nombre, capacidad y tarifa.");
    return;
}
```

---

## Alert

```java
Alert alerta = new Alert(Alert.AlertType.ERROR);
alerta.setTitle("No se pudo agregar");
alerta.setHeaderText(null);
alerta.setContentText(e.getMessage());
alerta.showAndWait();
```

INFORMATION · WARNING · ERROR · CONFIRMATION

---

## Confirmar antes de eliminar

```java
Alert confirmar = new Alert(Alert.AlertType.CONFIRMATION, "¿Eliminar " + s.getCodigo() + "?");
Optional<ButtonType> r = confirmar.showAndWait();
if (r.isPresent() && r.get() == ButtonType.OK) {
    sitios.remove(s);
    refrescarListado();
}
```

---

## Orden de los catch

```java
try { ... }
catch (NumberFormatException e) { ... }      // hija primero
catch (IllegalArgumentException e) { ... }   // padre después
```

---

## BorderPane

```text
┌──────────── top ────────────┐
│ left  │      center         │
│ form  │      listado        │
└─────────────────────────────┘
```

---

## El problema de hoy

```java
sitios.add(nuevo);
refrescarListado();   // ¡si se olvida, la vista miente!
```

Mañana: **ObservableList** + **TableView**

---

## Ticket de salida

1. ¿Qué capa cambió y cuál no?
2. ¿Por qué ese orden de catch?
3. ¿Qué problema tiene refrescarListado()?
