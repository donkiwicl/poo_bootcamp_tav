# Día 4 · Herencia y clases abstractas

**Equivale a la semana 4** · Rama: `dia04` · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=04)

## Objetivo

Modelar los dos tipos de sitio del camping con herencia: una clase abstracta `Sitio` con lo común y dos subclases, `SitioCarpa` y `Cabana`, que agregan lo propio y calculan su tarifa a su manera.

## Cronograma de la clase

| Módulo | Horario | Actividad |
|---|---|---|
| M15 | 19:01–19:40 | Repaso de composición y quiz de entrada |
| M16 | 19:41–20:20 | Herencia: `extends`, `super`, sobrescritura |
| — | 20:20–20:30 | Pausa |
| M17 | 20:31–21:10 | Live coding: `Sitio` abstracta y `SitioCarpa` |
| M18 | 21:11–21:50 | Taller: `Cabana` y menú que crea cada tipo |
| M19 | 21:51–~22:10 | Commit y ticket de salida |

## 1. ¿Por qué herencia?

Una carpa y una cabaña comparten código, nombre, capacidad y tarifa base, pero cada una tiene datos propios y cobra distinto. Sin herencia duplicaríamos todo; con herencia, lo común va una vez en el padre.

```
            Sitio (abstracta)
       codigo, nombre, capacidad, tarifaBaseNoche
       calcularTarifaNoche()  ← abstracto
              /            \
      SitioCarpa           Cabana
   tipoSuelo, conSombra   dormitorios, conCocina
```

## 2. Clase abstracta

```java
public abstract class Sitio {
    public abstract int calcularTarifaNoche();
    public abstract String getTipo();
}
```

- No se puede hacer `new Sitio(...)`.
- Un método `abstract` no tiene cuerpo: **obliga** a cada subclase a implementarlo.

## 3. `extends` y `super`

```java
public class SitioCarpa extends Sitio {
    public SitioCarpa(String codigo, String nombre, int capacidad, int tarifaBaseNoche,
                      String tipoSuelo, boolean conSombra) {
        super(codigo, nombre, capacidad, tarifaBaseNoche);   // siempre primero
        setTipoSuelo(tipoSuelo);
        this.conSombra = conSombra;
    }
}
```

`super(...)` llama al constructor del padre, que ya valida lo común.

## 4. Sobrescritura (`@Override`)

| Clase | `calcularTarifaNoche()` |
|---|---|
| `SitioCarpa` | base + $3.000 si tiene sombra |
| `Cabana` | base + $8.000 por cada dormitorio adicional + $10.000 si tiene cocina |

`toString()` de cada subclase llama a `super.toString()` y agrega sus datos.

Los atributos del padre son `private`: la subclase los lee con los getters (`getTarifaBaseNoche()`). `protected` también funcionaría, pero rompe el encapsulamiento dentro del paquete; en el curso preferimos getters.

## 5. Variable del padre, objeto de la hija

```java
Sitio nuevo;
if (tipo == 1) {
    nuevo = new SitioCarpa(...);
} else {
    nuevo = new Cabana(...);
}
gestor.agregarSitio(nuevo);
```

El gestor y la reserva siguen trabajando con `Sitio` y no cambiaron casi nada. Eso es lo que aprovecharemos mañana con polimorfismo.

## Ejercicio propuesto

1. Agrega a `Cabana` el atributo `conTinaja` (+$15.000 por noche).
2. Valida que la capacidad de una cabaña no supere `dormitorios * 3`.
3. Crea una tercera subclase `SitioCasaRodante` con `largoMetros` y conexión de agua.

## Ticket de salida

1. ¿Por qué `Sitio` es abstracta?
2. ¿Qué hace `super(...)` y por qué va primero?
3. ¿Cómo sabe Java qué `calcularTarifaNoche()` ejecutar?

---
[← Índice](../README.md) · [Día 3](dia03.md) · [Día 5](dia05.md)
