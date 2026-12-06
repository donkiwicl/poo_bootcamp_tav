# Mapa del caso · Camping Bosque Nativo

Dónde está cada concepto del curso dentro del proyecto. Úsalo para repasar: abre la rama del día y el archivo indicado.

## Unidad 1 · POO en Java

| Concepto | Día | Archivo |
|---|---|---|
| Variables, condicionales, ciclos | 1 | rama `dia01`: `Main.java` |
| Clase, objeto, constructor | 1 | `modelo/Cliente.java` |
| Encapsulamiento, getters, setters con validación | 2 | `modelo/Cliente.java`, `modelo/Sitio.java` |
| Método `static` (validar RUT) | 2 | `Cliente.esRutValido` |
| `toString()` | 2 | todas las clases del modelo |
| Composición ("tiene un") | 3 | `modelo/Reserva.java` |
| `LocalDate`, `ChronoUnit` | 3 | `Reserva.calcularNoches` |
| Atributo `static` compartido (id) | 3 | `Reserva.siguienteId` |
| `ArrayList`, búsqueda lineal, clase gestora | 3 | rama `dia03` a `dia06`: `gestor/GestorCamping.java` |
| Menú por consola con `Scanner` | 3 | rama `dia03` a `dia06`: `Main.java` |
| Clase abstracta, método abstracto | 4 | `modelo/Sitio.java` |
| Herencia, `extends`, `super` | 4 | `modelo/SitioCarpa.java`, `modelo/Cabana.java` |
| Sobrescritura `@Override` | 4 | `calcularTarifaNoche()` en cada subclase |
| Polimorfismo | 5 | `Reserva.calcularTarifaNocheConServicios` |
| Interfaz | 5 | `modelo/ConServicioElectrico.java` |
| `instanceof` con variable | 5 | `Reserva`, `SitioController.cargarEnFormulario` |
| Excepción propia (checked) | 5 | `excepciones/ReservaInvalidaException.java` |

## Unidad 2 · JavaFX

| Concepto | Día | Archivo |
|---|---|---|
| `Application`, `Stage`, `Scene` | 7 | `app/CampingApp.java` |
| FXML, `fx:id`, `onAction` | 7 | `resources/.../vista/*.fxml` |
| Controlador, `@FXML`, `initialize()` | 7 | `controlador/SitioController.java` |
| MVC: el controlador reemplaza a la gestora | 8 | `controlador/SitioController.java` |
| `Alert` y confirmación | 8 | `SitioController.mostrarAlerta`, `onEliminar` |
| `ObservableList`, `TableView`, `PropertyValueFactory` | 9 | `SitioController.configurarTabla` |
| Selección de fila, modo edición, `refresh()` | 9 | `SitioController` |
| Navegación entre vistas | 10 | `controlador/MenuController.java` |
| Singleton para datos compartidos | 10 | `datos/DatosCamping.java` |
| `ComboBox`, `DatePicker` | 10 | `controlador/ReservaController.java` |

## Unidad 3 · Persistencia

| Concepto | Día | Archivo |
|---|---|---|
| JSON con Gson, `TypeToken`, `record` | 12 | `persistencia/ArchivoJson.java`, `data/` |
| `try-with-resources` | 12 | `ArchivoJson`, todos los DAO |
| Modelo de tablas, PK, FK, `CHECK` | 13 | `sql/mysql/01_crear.sql`, `sql/oracle/01_crear.sql` |
| Herencia en una tabla | 13 | tabla `sitio` |
| JOIN, disponibilidad, agregación | 13 | `sql/*/03_consultas.sql` |
| Conexión JDBC configurable | 14 | `dao/ConexionBD.java`, `resources/db.properties` |
| Patrón DAO, `PreparedStatement`, `ResultSet` | 14 | `dao/SitioDAO.java` |
| Fila → objeto con subclase | 14 | `SitioDAO.mapear` |
| `LocalDate` ↔ `java.sql.Date`, id generado | 15 | `dao/ReservaDAO.java` |
| Controlador que escribe primero en la BD | 15 | `SitioController`, `ReservaController` |

---
[← Índice](../README.md)
