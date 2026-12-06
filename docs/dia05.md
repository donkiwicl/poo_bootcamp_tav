# Día 5 · Polimorfismo, interfaces y excepciones

**Equivale a la semana 5** · Rama: `dia05` · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=05)

## Objetivo

Aprovechar la jerarquía de sitios con polimorfismo, definir una capacidad común con una interfaz (`ConServicioElectrico`) y manejar los errores del negocio con una excepción propia. Al cierre: **simulacro tipo EP1**.

## Cronograma de la clase

| Módulo | Horario | Actividad |
|---|---|---|
| M15 | 19:01–19:40 | Repaso de herencia y quiz de entrada |
| M16 | 19:41–20:20 | Polimorfismo e interfaces |
| — | 20:20–20:30 | Pausa |
| M17 | 20:31–21:10 | Live coding: `ConServicioElectrico` y `ReservaInvalidaException` |
| M18 | 21:11–21:50 | Simulacro EP1 (enunciado corto, estructura de la prueba) |
| M19 | 21:51–~22:10 | Revisión del simulacro y ticket de salida |

## 1. Polimorfismo

Una misma llamada se comporta distinto según el objeto real:

```java
for (Sitio s : sitios) {
    System.out.println(s.getTipo() + ": $" + s.calcularTarifaNoche());
}
```

Si `s` es una `SitioCarpa`, se ejecuta su versión; si es una `Cabana`, la otra. El código que recorre la lista no necesita saberlo.

## 2. Interfaces

Una interfaz es un **contrato**: qué métodos debe tener una clase, sin decir cómo.

```java
public interface ConServicioElectrico {
    boolean tieneElectricidad();
    int recargoElectrico();
}

public class Cabana extends Sitio implements ConServicioElectrico { ... }
```

| Clase | `tieneElectricidad()` | `recargoElectrico()` |
|---|---|---|
| `SitioCarpa` | si tiene enchufe | $4.000 si tiene enchufe |
| `Cabana` | siempre | $2.000 por dormitorio |

Clase abstracta vs interfaz:

| | Clase abstracta | Interfaz |
|---|---|---|
| Relación | "es un" | "puede / cumple" |
| Atributos de instancia | Sí | No (solo constantes) |
| Cuántas | Se hereda de **una** | Se implementan **varias** |

## 3. `instanceof` y cast

```java
if (sitio instanceof ConServicioElectrico electrico) {
    tarifa += electrico.recargoElectrico();
}
```

Desde Java 16, `instanceof` con variable hace el cast automáticamente. La forma clásica sigue siendo válida: `ConServicioElectrico e = (ConServicioElectrico) s;`.

`Reserva.calcularTotal()` ahora suma el recargo eléctrico cuando corresponde.

## 4. Excepciones

| Tipo | Hereda de | ¿Obliga a capturar? | En el caso |
|---|---|---|---|
| Unchecked | `RuntimeException` | No | `IllegalArgumentException` en los setters |
| Checked | `Exception` | Sí (`try/catch` o `throws`) | `ReservaInvalidaException` |

```java
public Reserva crearReserva(...) throws ReservaInvalidaException {
    if (!estaDisponible(s, entrada, salida)) {
        throw new ReservaInvalidaException("El sitio ya está reservado en esas fechas");
    }
    ...
}
```

```java
try {
    gestor.crearReserva(...);
} catch (ReservaInvalidaException e) {
    System.out.println("No se pudo reservar: " + e.getMessage());
}
```

## 5. Disponibilidad

`Reserva.seCruzaCon(entrada, salida)` revisa si dos rangos de fechas se solapan: `entrada < salidaExistente && salida > entradaExistente`. El gestor la usa para impedir dos reservas del mismo sitio en las mismas noches.

## 6. Nuevas opciones del menú

- 9: listar sitios por tipo (usa `getTipo()`, polimórfico).
- 10: sitios con electricidad (usa la interfaz).
- 8: ahora muestra los ingresos totales.

## Preparación EP1

La EP1 evalúa lo visto entre los días 1 y 5: clases encapsuladas con validaciones, herencia con clase abstracta, interfaz, colecciones y clase gestora con menú. Repasa este caso de punta a punta y resuelve el ejercicio de hoy.

## Ejercicio propuesto

1. Opción "Cabañas con cocina" usando `instanceof Cabana`.
2. `ReservaInvalidaException` cuando la reserva supera 14 noches.
3. Método `cancelarReserva(int id)` en el gestor.

## Ticket de salida

1. ¿Qué es polimorfismo, en una frase y con un ejemplo del caso?
2. ¿Cuándo usar interfaz en vez de clase abstracta?
3. ¿Qué diferencia hay entre una excepción checked y una unchecked?

---
[← Índice](../README.md) · [Día 4](dia04.md) · [Día 6](dia06.md)
