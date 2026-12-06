# Día 5
## Polimorfismo, interfaces y excepciones

Camping Bosque Nativo · DSY1102 Bootcamp TAV

<span class="small">Equivale a la semana 5 · Rama `dia05`</span>

---

## Polimorfismo

> Una misma llamada, distinto comportamiento según el objeto real.

```java
for (Sitio s : sitios) {
    System.out.println(s.getTipo() + ": $" + s.calcularTarifaNoche());
}
```

```text
Carpa: $18000
Carpa: $25000
Cabaña: $63000
```

---

## Interfaz = contrato

```java
public interface ConServicioElectrico {
    boolean tieneElectricidad();
    int recargoElectrico();
}
```

```java
public class SitioCarpa extends Sitio implements ConServicioElectrico
public class Cabana     extends Sitio implements ConServicioElectrico
```

---

## Cada una cumple a su manera

| | tieneElectricidad | recargoElectrico |
|---|---|---|
| SitioCarpa | si tiene enchufe | $4.000 |
| Cabana | siempre | $2.000 × dormitorio |

---

## Abstracta vs interfaz

| | Abstracta | Interfaz |
|---|---|---|
| Relación | es un | puede / cumple |
| Atributos | sí | solo constantes |
| Cuántas | una | varias |

---

## instanceof

```java
public int calcularTarifaNocheConServicios() {
    int tarifa = sitio.calcularTarifaNoche();
    if (sitio instanceof ConServicioElectrico electrico) {
        tarifa += electrico.recargoElectrico();
    }
    return tarifa;
}
```

---

## Excepciones

| | Hereda de | ¿Obliga? | Ejemplo |
|---|---|---|---|
| Unchecked | RuntimeException | no | IllegalArgumentException |
| Checked | Exception | sí | ReservaInvalidaException |

---

## Excepción propia

```java
public class ReservaInvalidaException extends Exception {
    public ReservaInvalidaException(String mensaje) {
        super(mensaje);
    }
}
```

---

## Lanzar

```java
public Reserva crearReserva(...) throws ReservaInvalidaException {
    if (!estaDisponible(s, entrada, salida)) {
        throw new ReservaInvalidaException(
            "El sitio " + s.getCodigo() + " ya está reservado en esas fechas");
    }
    ...
}
```

---

## Capturar

```java
try {
    Reserva r = gestor.crearReserva(rut, codigo, entrada, salida, personas);
    System.out.println("Creada: " + r);
} catch (ReservaInvalidaException e) {
    System.out.println("No se pudo reservar: " + e.getMessage());
}
```

---

## ¿Se cruzan las fechas?

```java
public boolean seCruzaCon(LocalDate entrada, LocalDate salida) {
    return entrada.isBefore(fechaSalida) && salida.isAfter(fechaEntrada);
}
```

```text
existente:  |----10----13----|
nueva:              |12----14|   → se cruza
nueva:                     |13--15|  → libre
```

---

## Simulacro EP1

- Clase encapsulada con validaciones
- Clase abstracta + 2 subclases
- Interfaz
- ArrayList + clase gestora
- Menú por consola

---

## Ticket de salida

1. Polimorfismo con un ejemplo del caso
2. ¿Interfaz o clase abstracta?
3. ¿Checked vs unchecked?
