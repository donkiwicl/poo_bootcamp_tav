# Día 9
## TableView y ObservableList

Camping Bosque Nativo · DSY1102 Bootcamp TAV

<span class="small">Equivale a la semana 9 · Rama `dia09`</span>

---

## Ayer

```java
sitios.add(nuevo);
refrescarListado();   // a mano
```

## Hoy

```java
sitios.add(nuevo);    // la tabla se actualiza sola
```

---

## ObservableList

```java
private final ObservableList<Sitio> sitios =
        FXCollections.observableArrayList();

tablaSitios.setItems(sitios);
```

Una lista que **avisa** cuando cambia.

---

## TableView en FXML

```xml
<TableView fx:id="tablaSitios">
    <columns>
        <TableColumn fx:id="colCodigo" text="Código"/>
        <TableColumn fx:id="colTipo" text="Tipo"/>
        <TableColumn fx:id="colNombre" text="Nombre"/>
        <TableColumn fx:id="colCapacidad" text="Capacidad"/>
        <TableColumn fx:id="colTarifa" text="Tarifa/noche"/>
    </columns>
</TableView>
```

---

## Columnas en el controlador

```java
@FXML private TableColumn<Sitio, String> colCodigo;
@FXML private TableColumn<Sitio, Integer> colTarifa;

colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));  // getCodigo()

colTarifa.setCellValueFactory(fila ->
    new SimpleIntegerProperty(fila.getValue().calcularTarifaNoche()).asObject());
```

---

## ⚠ PropertyValueFactory

`"codigo"` → `getCodigo()`

`"tipo"` → `getTipo()`

Nombre mal escrito → **columna vacía, sin error**

---

## Selección

```java
tablaSitios.getSelectionModel().selectedItemProperty().addListener(
    (obs, anterior, seleccionado) -> {
        if (seleccionado != null) {
            cargarEnFormulario(seleccionado);
        }
    });
```

---

## CRUD

| | Método | Cómo |
|---|---|---|
| C | onAgregar | `sitios.add` |
| R | — | `setItems` |
| U | onActualizar | setters + `refresh()` |
| D | onEliminar | confirmar + `sitios.remove` |

---

## ¿Por qué refresh()?

- `add` / `remove` → cambia **la lista** → avisa
- `setNombre(...)` → cambia **un objeto** → no avisa

```java
s.setNombre(txtNombre.getText());
tablaSitios.refresh();
```

---

## Modo edición

- Código y tipo: bloqueados
- Agregar: deshabilitado
- Actualizar / Eliminar: habilitados

---

## Ejercicio

1. Columna "Electricidad" (Sí/No)
2. Filtro por nombre con `FilteredList`
3. Doble clic → detalle

---

## Ticket de salida

1. ¿ArrayList vs ObservableList?
2. ¿Qué busca `PropertyValueFactory("capacidad")`?
3. ¿Por qué `refresh()` al actualizar?
