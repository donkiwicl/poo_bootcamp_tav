# Día 3
## Composición, ArrayList y clase gestora

Camping Bosque Nativo · DSY1102 Bootcamp TAV

<span class="small">Equivale a la semana 3 · Rama `dia03`</span>

---

## Relaciones entre clases

| Relación | Se lee | Ejemplo |
|---|---|---|
| Composición | "tiene un" | Reserva → Cliente, Sitio |
| Herencia | "es un" | Cabaña → Sitio *(día 4)* |

---

## Reserva

```java
public class Reserva {
    private static int siguienteId = 1;

    private final int id;
    private Cliente cliente;      // tiene un
    private Sitio sitio;          // tiene un
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private int personas;
}
```

---

## Validar en el constructor

```java
if (!fechaSalida.isAfter(fechaEntrada)) {
    throw new IllegalArgumentException("La salida debe ser posterior");
}
if (!sitio.admite(personas)) {
    throw new IllegalArgumentException("Supera la capacidad");
}
```

---

## Fechas con LocalDate

```java
LocalDate entrada = LocalDate.parse("2030-01-10");
long noches = ChronoUnit.DAYS.between(entrada, salida);

boolean alta = entrada.getMonth() == Month.JANUARY;
```

---

## Calcular el total

```java
public int calcularTotal() {
    double total = sitio.calcularTarifaNoche() * calcularNoches();
    if (esTemporadaAlta()) {
        total = total * (1 + RECARGO_TEMPORADA_ALTA);   // 0.20
    }
    return (int) Math.round(total);
}
```

---

## ArrayList

```java
ArrayList<Sitio> sitios = new ArrayList<>();
sitios.add(s);
sitios.remove(s);
sitios.size();
for (Sitio s : sitios) { ... }
```

Crece solo. Guarda objetos.

---

## La clase gestora

```java
public class GestorCamping {
    private final ArrayList<Sitio> sitios = new ArrayList<>();
    private final ArrayList<Cliente> clientes = new ArrayList<>();
    private final ArrayList<Reserva> reservas = new ArrayList<>();

    public boolean agregarSitio(Sitio s) { ... }
    public Sitio buscarSitio(String codigo) { ... }
    public boolean eliminarSitio(String codigo) { ... }
    public Reserva crearReserva(...) { ... }
}
```

---

## Buscar: recorrido lineal

```java
public Sitio buscarSitio(String codigo) {
    for (Sitio s : sitios) {
        if (s.getCodigo().equalsIgnoreCase(codigo.trim())) {
            return s;
        }
    }
    return null;
}
```

---

## Devolver una copia

```java
public ArrayList<Sitio> listarSitios() {
    return new ArrayList<>(sitios);
}
```

Encapsulamiento también para las listas.

---

## Menú por consola

```java
do {
    mostrarMenu();
    opcion = leerEntero("Opción: ");
    try {
        switch (opcion) {
            case 1 -> listarSitios();
            case 7 -> crearReserva();
            ...
        }
    } catch (IllegalArgumentException e) {
        System.out.println("Error: " + e.getMessage());
    }
} while (opcion != 0);
```

---

## Ejercicio

1. Buscar cliente por RUT
2. Reservas de un cliente
3. `calcularIngresosTotales()`

---

## Ticket de salida

1. ¿Qué relación hay entre Reserva y Cliente?
2. ¿Por qué devolver una copia de la lista?
3. ¿Para qué sirve `static` en `siguienteId`?
