# Día 4
## Herencia y clases abstractas

Camping Bosque Nativo · DSY1102 Bootcamp TAV

<span class="small">Equivale a la semana 4 · Rama `dia04`</span>

---

## Dos tipos de sitio

| | Carpa | Cabaña |
|---|---|---|
| Código, nombre, capacidad, tarifa | ✔ | ✔ |
| Tipo de suelo, sombra | ✔ | |
| Dormitorios, cocina | | ✔ |
| Cómo cobra | base + sombra | base + dormitorios + cocina |

---

## Jerarquía

```text
            Sitio  (abstracta)
   codigo · nombre · capacidad · tarifaBaseNoche
         calcularTarifaNoche()  ← abstracto
             /                 \
      SitioCarpa              Cabana
 tipoSuelo · conSombra   dormitorios · conCocina
```

"Una cabaña **es un** sitio"

---

## Clase abstracta

```java
public abstract class Sitio {
    private String codigo;
    // ...
    public abstract int calcularTarifaNoche();
    public abstract String getTipo();
}
```

- No hay `new Sitio(...)`
- Obliga a las hijas a implementar

---

## extends y super

```java
public class SitioCarpa extends Sitio {
    private String tipoSuelo;
    private boolean conSombra;

    public SitioCarpa(String codigo, String nombre, int capacidad,
                      int tarifaBaseNoche, String tipoSuelo, boolean conSombra) {
        super(codigo, nombre, capacidad, tarifaBaseNoche);
        setTipoSuelo(tipoSuelo);
        this.conSombra = conSombra;
    }
}
```

---

## @Override: cada una cobra distinto

```java
// SitioCarpa
@Override
public int calcularTarifaNoche() {
    return getTarifaBaseNoche() + (conSombra ? RECARGO_SOMBRA : 0);
}
```

```java
// Cabana
@Override
public int calcularTarifaNoche() {
    int t = getTarifaBaseNoche() + (dormitorios - 1) * RECARGO_POR_DORMITORIO_ADICIONAL;
    if (conCocina) t += RECARGO_COCINA;
    return t;
}
```

---

## super.toString()

```java
@Override
public String toString() {
    return super.toString() + " - suelo de " + tipoSuelo;
}
```

```text
[C-01] Carpa: Sitio junto al estero - capacidad 4 - $18000 por noche - suelo de pasto
[K-01] Cabaña: Los Arrayanes - capacidad 5 - $63000 por noche - 2 dormitorio(s), con cocina
```

---

## private + getters vs protected

- Atributos del padre: `private`
- La hija usa `getTarifaBaseNoche()`
- `protected` funciona, pero abre el atributo a todo el paquete

---

## Variable padre, objeto hijo

```java
Sitio nuevo;
if (tipo == 1) {
    nuevo = new SitioCarpa(...);
} else {
    nuevo = new Cabana(...);
}
gestor.agregarSitio(nuevo);
```

El gestor no cambió: trabaja con `Sitio`.

---

## Ejercicio

1. `conTinaja` en Cabana (+$15.000)
2. Capacidad ≤ dormitorios × 3
3. Nueva subclase `SitioCasaRodante`

---

## Ticket de salida

1. ¿Por qué `Sitio` es abstracta?
2. ¿Qué hace `super(...)`?
3. ¿Cómo sabe Java qué tarifa calcular?
