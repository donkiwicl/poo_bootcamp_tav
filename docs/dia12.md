# Día 12 · Persistencia JSON · lanzamiento EFT

**Equivale a la semana 12** · Rama: `dia12` · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=12)

## Objetivo

Que los datos del camping sobrevivan al cierre de la aplicación guardándolos en archivos JSON con Gson. Además, se lanza el **Encargo Final Transversal (EFT)** en parejas.

## Cronograma de la clase

| Módulo | Horario | Actividad |
|---|---|---|
| M15 | 19:01–19:40 | Entrega de resultados EP2 y quiz de entrada |
| M16 | 19:41–20:20 | JSON y Gson |
| — | 20:20–20:30 | Pausa |
| M17 | 20:31–21:10 | Live coding: `ArchivoJson` |
| M18 | 21:11–21:50 | **Lanzamiento EFT**: parejas y registro del caso |
| M19 | 21:51–~22:10 | Commit y ticket de salida |

## 1. JSON

```json
{
  "rut": "12.345.678-5",
  "nombre": "Ana Pérez",
  "email": "ana@correo.cl",
  "telefono": "+56 9 1234 5678"
}
```

Texto con pares `"clave": valor`. Objetos `{ }`, listas `[ ]`. Los archivos de ejemplo están en la carpeta `data/`.

## 2. Gson en el `pom.xml`

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.11.0</version>
</dependency>
```

## 3. Escribir y leer

```java
Gson gson = new GsonBuilder().setPrettyPrinting().create();

// escribir
try (Writer w = Files.newBufferedWriter(ruta, StandardCharsets.UTF_8)) {
    gson.toJson(clientes, w);
}

// leer
Type tipo = new TypeToken<List<Cliente>>() { }.getType();
try (Reader r = Files.newBufferedReader(ruta, StandardCharsets.UTF_8)) {
    List<Cliente> lista = gson.fromJson(r, tipo);
}
```

- `try (...)` (*try-with-resources*) cierra el archivo aunque ocurra un error.
- `TypeToken` le dice a Gson que es una **lista de** `Cliente`, no una lista cualquiera.

## 4. Tres decisiones de diseño

| Problema | Decisión |
|---|---|
| Gson no puede crear un `Sitio` (es abstracta) | Un archivo por subclase: `carpas.json` y `cabanas.json` |
| Una reserva tiene un cliente y un sitio completos | `reservas.json` guarda solo `rut` y `codigoSitio`; al leer se reconstruyen las referencias |
| `LocalDate` no es un tipo simple para Gson | Se guarda como texto `"2030-01-10"` y se lee con `LocalDate.parse` |

Para la reserva se usa un `record`: una clase de datos inmutable en una línea.

```java
private record ReservaJson(int id, String rut, String codigoSitio,
                           String fechaEntrada, String fechaSalida, int personas) { }
```

> Ojo: Gson crea los objetos **sin pasar por el constructor**, así que no ejecuta los setters. Si alguien edita el JSON a mano con datos inválidos, entran igual. En la base de datos (días 13 a 15) los volveremos a crear con el constructor.

## 5. Cuándo se guarda

- Botón **Guardar** del menú.
- Al cerrar la aplicación: `CampingApp.stop()` llama a `DatosCamping.getInstancia().guardar()`.

Al iniciar, `DatosCamping` lee `data/` si existe; si no, usa los datos de ejemplo.

## 6. EFT: Encargo Final Transversal

**Modalidad:** parejas, con un caso de negocio propuesto por la pareja, defensa oral.

**El sistema debe incluir, como mínimo**, las mismas piezas que construimos en el camping:

- Modelo encapsulado con validaciones.
- Clase abstracta con al menos dos subclases y una interfaz.
- Aplicación JavaFX con MVC, al menos dos vistas, `TableView` y validaciones con `Alert`.
- Persistencia en base de datos (MySQL u Oracle) con patrón DAO.
- Repositorio Git de la pareja con commits de ambos integrantes.

**Plazos** (todas las entregas vencen el sábado a las 11:59 AM):

| Hito | Cuándo |
|---|---|
| Registro del caso | Sábado de esta semana |
| Avance revisado en clase | Día 16 |
| Entrega de caso y código | Sábado de la semana del día 17 |
| Defensa | Día 18 |

**Registro del caso** (en el formulario indicado por el docente):

1. Integrantes.
2. Nombre del negocio y descripción en tres líneas.
3. Clase abstracta, sus dos subclases y la interfaz propuestas.
4. Vistas que tendrá la aplicación.
5. URL del repositorio.

La evaluación usa la rúbrica oficial del EFT.

## Ejercicio propuesto

1. Agrega al menú un botón "Recargar" que vuelva a leer los JSON.
2. Haz que `guardar()` cree un respaldo `data/respaldo/` antes de sobrescribir.
3. Abre `data/reservas.json`, cambia el rut por uno inexistente y observa qué pasa al cargar.

## Ticket de salida

1. ¿Por qué hay un archivo por subclase de `Sitio`?
2. ¿Qué guarda `reservas.json` en lugar del cliente completo?
3. ¿Qué validación se pierde al leer con Gson y por qué?

---
[← Índice](../README.md) · [Día 11](dia11.md) · [Día 13](dia13.md)
