# Día 3 · Composición, ArrayList y clase gestora

**Equivale a la semana 3** · Rama: `dia03` · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=03)

## Objetivo

Relacionar objetos entre sí (una `Reserva` tiene un `Cliente` y un `Sitio`), guardar muchos objetos en `ArrayList` y centralizar el CRUD en una clase gestora con un menú por consola.

## Cronograma de la clase

| Módulo | Horario | Actividad |
|---|---|---|
| M15 | 19:01–19:40 | Repaso de encapsulamiento y quiz de entrada |
| M16 | 19:41–20:20 | Relaciones entre clases y `LocalDate` |
| — | 20:20–20:30 | Pausa |
| M17 | 20:31–21:10 | Live coding: `ArrayList` y `GestorCamping` |
| M18 | 21:11–21:50 | Taller: menú por consola |
| M19 | 21:51–~22:10 | Commit y ticket de salida |

## 1. Relaciones entre clases

| Relación | Se lee | En el caso |
|---|---|---|
| Composición / agregación | "tiene un" | `Reserva` tiene un `Cliente` y un `Sitio` |
| Herencia (día 4) | "es un" | `Cabana` es un `Sitio` |

```java
public class Reserva {
    private Cliente cliente;
    private Sitio sitio;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private int personas;
}
```

La reserva valida en su constructor: cliente y sitio no nulos, salida posterior a la entrada y personas dentro de la capacidad del sitio.

## 2. Fechas con `LocalDate`

```java
LocalDate entrada = LocalDate.parse("2030-01-10");
long noches = ChronoUnit.DAYS.between(entrada, salida);
entrada.getMonth() == Month.JANUARY
```

`calcularTotal()` multiplica tarifa × noches y suma 20 % si la entrada es en diciembre, enero o febrero (constante `RECARGO_TEMPORADA_ALTA`).

## 3. `static` para el id

`private static int siguienteId` es compartido por todas las reservas: cada `new Reserva(...)` toma el siguiente número.

## 4. `ArrayList`

```java
ArrayList<Sitio> sitios = new ArrayList<>();
sitios.add(s);
sitios.remove(s);
sitios.size();
for (Sitio s : sitios) { ... }
```

## 5. La clase gestora

`GestorCamping` es dueña de las tres listas y ofrece el CRUD:

| Operación | Sitios | Clientes | Reservas |
|---|---|---|---|
| Crear | `agregarSitio` (sin código repetido) | `agregarCliente` (sin RUT repetido) | `crearReserva` |
| Leer | `buscarSitio`, `listarSitios` | `buscarCliente`, `listarClientes` | `listarReservas` |
| Eliminar | `eliminarSitio` (si no tiene reservas) | — | — |

Los métodos `listar...` devuelven **una copia** de la lista: desde afuera nadie puede alterar la lista interna. Es encapsulamiento aplicado a colecciones.

## 6. Menú por consola

`Main` usa `Scanner`, un `do-while` y un `switch`. Los métodos `leerEntero` y `leerFecha` repiten la pregunta hasta recibir un dato válido. Un `try/catch` alrededor del `switch` muestra los errores de validación sin cerrar el programa.

Prueba: crea una reserva de 3 noches en `C-01` con 3 personas en enero → total $64.800.

## Ejercicio propuesto

1. Opción "Buscar cliente por RUT".
2. Opción "Reservas de un cliente": lista solo las reservas de un RUT.
3. Método `calcularIngresosTotales()` en el gestor.

## Ticket de salida

1. ¿Qué relación hay entre `Reserva` y `Cliente`?
2. ¿Por qué `listarSitios()` devuelve una copia?
3. ¿Para qué sirve `static` en `siguienteId`?

---
[← Índice](../README.md) · [Día 2](dia02.md) · [Día 4](dia04.md)
