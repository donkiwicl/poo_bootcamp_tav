# Día 7 · JavaFX: Stage, Scene y FXML

**Equivale a la semana 7** · Rama: `dia07` · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=07)

## Objetivo

Crear la primera ventana del camping con JavaFX: un formulario FXML que crea una carpa o una cabaña usando **el mismo modelo** de la unidad 1, con sus mismas validaciones.

## Cronograma de la clase

| Módulo | Horario | Actividad |
|---|---|---|
| M15 | 19:01–19:40 | Entrega de resultados EP1 y quiz de entrada |
| M16 | 19:41–20:20 | Arquitectura JavaFX y dependencias en Maven |
| — | 20:20–20:30 | Pausa |
| M17 | 20:31–21:10 | Live coding: FXML y controlador |
| M18 | 21:11–21:50 | Taller: formulario que cambia según el tipo |
| M19 | 21:51–~22:10 | Commit y ticket de salida |

## 1. JavaFX en el `pom.xml`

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

Y el plugin `javafx-maven-plugin` para ejecutar con `mvn javafx:run`. Después de editar el `pom.xml`, recarga Maven en el IDE.

## 2. Las piezas

```
Application  →  Stage (ventana)  →  Scene (contenido)  →  nodos (VBox, Label, TextField…)
```

```java
public class CampingApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                CampingApp.class.getResource("/cl/duoc/camping/vista/sitio-form-view.fxml"));
        stage.setScene(new Scene(loader.load(), 520, 520));
        stage.setTitle("Camping Bosque Nativo");
        stage.show();
    }
}
```

Si el IDE muestra "JavaFX runtime components are missing", ejecuta `Launcher` en vez de `CampingApp`.

## 3. FXML: el diseño separado del código

El archivo `src/main/resources/cl/duoc/camping/vista/sitio-form-view.fxml` describe la ventana. Se puede editar a mano o con **Scene Builder**.

| En el FXML | Para qué |
|---|---|
| `fx:controller="...SitioFormController"` | Clase que maneja esta vista |
| `fx:id="txtCodigo"` | Nombre con que el controlador ve el control |
| `onAction="#onCrear"` | Método que se ejecuta al presionar |

Contenedores usados: `VBox` (vertical), `HBox` (horizontal), `GridPane` (filas y columnas).

## 4. El controlador

```java
@FXML private TextField txtCodigo;     // mismo nombre que el fx:id

@FXML
public void initialize() {             // se ejecuta al cargar la vista
    cbTipo.getItems().addAll("Carpa", "Cabaña");
}

@FXML
public void onCrear() { ... }          // onAction="#onCrear"
```

## 5. Reutilizar el modelo

`onCrear()` lee los campos, convierte a `int` con `Integer.parseInt` y crea `SitioCarpa` o `Cabana`. Si algo falla:

- `NumberFormatException`: escribieron letras donde iba un número.
- `IllegalArgumentException`: lo rechazó el modelo (código vacío, capacidad fuera de rango…).

El mensaje se muestra en un `Label` en rojo. **No se duplicó ninguna validación**: las del día 2 y 4 siguen funcionando en la ventana.

## 6. Mostrar y ocultar

`onCambiarTipo()` muestra el panel de carpa o el de cabaña. `setManaged(false)` hace que el panel oculto no ocupe espacio.

## Cómo ejecutar

```bash
mvn javafx:run
```

La versión de consola (`Main`) sigue disponible con `mvn compile exec:java` hasta mañana.

## Ejercicio propuesto

1. Agrega un `TextArea` donde se acumulen los sitios creados.
2. Deshabilita el botón "Crear" si el código está vacío.
3. Cambia el color de fondo de la ventana con `style`.

## Ticket de salida

1. ¿Qué relación hay entre `fx:id` y un atributo `@FXML`?
2. ¿Qué diferencia hay entre `Stage` y `Scene`?
3. ¿Por qué no hubo que reescribir las validaciones?

---
[← Índice](../README.md) · [Día 6](dia06.md) · [Día 8](dia08.md)
