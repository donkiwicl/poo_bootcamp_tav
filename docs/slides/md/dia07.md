# Día 7
## JavaFX: Stage, Scene y FXML

Camping Bosque Nativo · DSY1102 Bootcamp TAV

<span class="small">Equivale a la semana 7 · Rama `dia07`</span>

---

## De la consola a la ventana

- Unidad 1: el modelo + menú por consola
- Unidad 2: **el mismo modelo** + ventanas

---

## JavaFX en Maven

```xml
<dependency>
    <groupId>org.openjfx</groupId>
    <artifactId>javafx-controls</artifactId>
    <version>21.0.6</version>
</dependency>
<dependency>
    <groupId>org.openjfx</groupId>
    <artifactId>javafx-fxml</artifactId>
    <version>21.0.6</version>
</dependency>
```

```bash
mvn javafx:run
```

---

## Las piezas

```text
Application → Stage → Scene → nodos
             ventana  contenido  VBox, Label, TextField...
```

---

## Application

```java
public class CampingApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(CampingApp.class.getResource(
                "/cl/duoc/camping/vista/sitio-form-view.fxml"));
        stage.setScene(new Scene(loader.load(), 520, 520));
        stage.setTitle("Camping Bosque Nativo");
        stage.show();
    }
}
```

---

## FXML

```xml
<VBox fx:controller="cl.duoc.camping.controlador.SitioFormController" spacing="12">
    <Label text="Nuevo sitio"/>
    <TextField fx:id="txtCodigo" promptText="C-03"/>
    <Button text="Crear sitio" onAction="#onCrear"/>
    <Label fx:id="lblResultado"/>
</VBox>
```

---

## La conexión

| FXML | Controlador |
|---|---|
| `fx:controller` | la clase |
| `fx:id="txtCodigo"` | `@FXML private TextField txtCodigo;` |
| `onAction="#onCrear"` | `@FXML public void onCrear()` |

---

## initialize()

```java
@FXML
public void initialize() {
    cbTipo.getItems().addAll("Carpa", "Cabaña");
    cbTipo.getSelectionModel().selectFirst();
    onCambiarTipo();
}
```

Se ejecuta solo, después de cargar el FXML.

---

## Crear con el modelo de siempre

```java
@FXML
public void onCrear() {
    try {
        int capacidad = Integer.parseInt(txtCapacidad.getText().trim());
        ...
        sitio = new SitioCarpa(codigo, nombre, capacidad, tarifa, ...);
        lblResultado.setText("Creado: " + sitio);
    } catch (NumberFormatException e) {
        mostrarError("Deben ser números enteros");
    } catch (IllegalArgumentException e) {
        mostrarError(e.getMessage());
    }
}
```

---

## Mostrar / ocultar

```java
panelCarpa.setVisible(esCarpa);
panelCarpa.setManaged(esCarpa);   // no ocupa espacio
```

---

## Contenedores

| | |
|---|---|
| VBox | uno debajo de otro |
| HBox | uno al lado de otro |
| GridPane | filas y columnas |

---

## Ejercicio

1. TextArea con los sitios creados
2. Botón deshabilitado si el código está vacío
3. Estilo de fondo

---

## Ticket de salida

1. ¿fx:id ↔ @FXML?
2. ¿Stage vs Scene?
3. ¿Por qué no reescribimos validaciones?
