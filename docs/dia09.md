# Día 9 · TableView y ObservableList

**Equivale a la semana 9** · Rama: `dia09` · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=09)

## Objetivo

Reemplazar el listado de texto por una `TableView` conectada a una `ObservableList`, y completar el CRUD desde la interfaz: seleccionar una fila, editarla y eliminarla.

## Cronograma de la clase

| Módulo | Horario | Actividad |
|---|---|---|
| M15 | 19:01–19:40 | Repaso de MVC y quiz de entrada |
| M16 | 19:41–20:20 | `ObservableList` y `TableView` |
| — | 20:20–20:30 | Pausa |
| M17 | 20:31–21:10 | Live coding: columnas y selección |
| M18 | 21:11–21:50 | Taller: actualizar y eliminar desde la tabla |
| M19 | 21:51–~22:10 | Commit y ticket de salida |

## 1. `ObservableList`

```java
private final ObservableList<Sitio> sitios = FXCollections.observableArrayList();
tablaSitios.setItems(sitios);
```

Es una lista que **avisa** cuando cambia. La tabla la escucha: un `add` o un `remove` aparece en pantalla sin llamar a nada. Adiós `refrescarListado()`.

## 2. Columnas

En el FXML:

```xml
<TableView fx:id="tablaSitios">
    <columns>
        <TableColumn fx:id="colCodigo" text="Código"/>
        ...
    </columns>
</TableView>
```

En el controlador:

```java
@FXML private TableView<Sitio> tablaSitios;
@FXML private TableColumn<Sitio, String> colCodigo;   // <tipo de fila, tipo de celda>

colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));   // llama a getCodigo()
colTarifa.setCellValueFactory(fila ->
        new SimpleIntegerProperty(fila.getValue().calcularTarifaNoche()).asObject());
```

- `PropertyValueFactory("x")` busca `getX()`. Si el nombre no coincide, la columna sale vacía sin error.
- Para un valor calculado (`calcularTarifaNoche()`), una lambda.

## 3. Selección

```java
tablaSitios.getSelectionModel().selectedItemProperty().addListener(
        (obs, anterior, seleccionado) -> {
            if (seleccionado != null) cargarEnFormulario(seleccionado);
        });
```

Al hacer clic en una fila, sus datos pasan al formulario y la vista entra en **modo edición**: código y tipo bloqueados, "Agregar" deshabilitado, "Actualizar" y "Eliminar" habilitados.

## 4. CRUD completo

| Operación | Método | Detalle |
|---|---|---|
| Create | `onAgregar()` | `sitios.add(nuevo)` |
| Read | `tablaSitios.setItems(sitios)` | automático |
| Update | `onActualizar()` | setters del objeto + `tablaSitios.refresh()` |
| Delete | `onEliminar()` | confirmación + `sitios.remove(s)` |

¿Por qué `refresh()` en Update? La `ObservableList` avisa cuando **la lista** cambia (agregar, quitar), no cuando cambia **un atributo** de un objeto que ya estaba. Al editar con setters hay que pedir el redibujo.

## 5. `instanceof` al editar

```java
if (s instanceof SitioCarpa carpa) {
    carpa.setConSombra(chkSombra.isSelected());
} else if (s instanceof Cabana cabana) {
    cabana.setDormitorios(...);
}
```

Lo mismo del día 5, ahora en la interfaz.

## 6. Listener sobre la lista

```java
sitios.addListener((ListChangeListener<Sitio>) cambio -> actualizarTotal());
```

El contador de sitios también se actualiza solo.

## Ejercicio propuesto

1. Columna "Electricidad" que muestre "Sí"/"No" usando la interfaz `ConServicioElectrico`.
2. Campo de búsqueda que filtre la tabla por nombre (pista: `FilteredList`).
3. Doble clic en una fila abre un `Alert` con el `toString()` completo.

## Ticket de salida

1. ¿Qué diferencia hay entre `ArrayList` y `ObservableList`?
2. ¿Qué método busca `PropertyValueFactory("capacidad")`?
3. ¿Por qué al actualizar hay que llamar a `refresh()`?

---
[← Índice](../README.md) · [Día 8](dia08.md) · [Día 10](dia10.md)
