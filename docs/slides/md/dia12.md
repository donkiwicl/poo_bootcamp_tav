# Día 12
## Persistencia JSON · lanzamiento EFT

Camping Bosque Nativo · DSY1102 Bootcamp TAV

<span class="small">Equivale a la semana 12 · Rama `dia12`</span>

---

## El problema

Cerramos la app → **se pierde todo**

---

## JSON

```json
[
  {
    "rut": "12.345.678-5",
    "nombre": "Ana Pérez",
    "email": "ana@correo.cl"
  }
]
```

`{ }` objeto · `[ ]` lista · `"clave": valor`

---

## Gson

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.11.0</version>
</dependency>
```

---

## Escribir

```java
Gson gson = new GsonBuilder().setPrettyPrinting().create();

try (Writer w = Files.newBufferedWriter(ruta, StandardCharsets.UTF_8)) {
    gson.toJson(clientes, w);
}
```

try-with-resources: **siempre cierra** el archivo

---

## Leer

```java
Type tipo = new TypeToken<List<Cliente>>() { }.getType();

try (Reader r = Files.newBufferedReader(ruta, StandardCharsets.UTF_8)) {
    List<Cliente> lista = gson.fromJson(r, tipo);
}
```

---

## Decisiones de diseño

| Problema | Solución |
|---|---|
| Sitio es abstracta | carpas.json + cabanas.json |
| Reserva tiene objetos | guardar rut y código |
| LocalDate | texto "2030-01-10" |

---

## record

```java
private record ReservaJson(int id, String rut, String codigoSitio,
                           String fechaEntrada, String fechaSalida,
                           int personas) { }
```

Clase de datos inmutable en una línea.

---

## ⚠ Gson y el constructor

Gson **no llama al constructor** → no valida.

Un JSON editado a mano puede meter datos inválidos.

---

## ¿Cuándo se guarda?

- Botón **Guardar**
- Al cerrar: `CampingApp.stop()`

---

<!-- .slide: data-background="#1f5132" -->

# EFT

## Encargo Final Transversal

---

## EFT: modalidad

- **Parejas**
- Caso de negocio **propio**
- **Defensa** oral

---

## EFT: mínimo técnico

- Modelo encapsulado con validaciones
- Abstracta + 2 subclases + interfaz
- JavaFX MVC, 2+ vistas, TableView, Alert
- BD (MySQL u Oracle) + DAO
- Git con commits de ambos

---

## EFT: plazos

| Hito | Cuándo |
|---|---|
| Registro del caso | sábado de esta semana, 11:59 |
| Avance en clase | día 16 |
| Entrega caso + código | sábado de la semana del día 17, 11:59 |
| Defensa | día 18 |

---

## Registro del caso

1. Integrantes
2. Negocio en 3 líneas
3. Abstracta, subclases e interfaz
4. Vistas
5. URL del repo

---

## Ticket de salida

1. ¿Por qué un archivo por subclase?
2. ¿Qué guarda reservas.json?
3. ¿Qué validación se pierde con Gson?
