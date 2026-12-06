# Día 2 · Clases, objetos y encapsulamiento

**Equivale a la semana 2** · Rama: `dia02` · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=02)

## Objetivo

Proteger los objetos del caso para que nunca queden con datos inválidos: atributos `private`, getters, setters con validación y constructores que reutilizan esas validaciones.

## Cronograma de la clase

| Módulo | Horario | Actividad |
|---|---|---|
| M15 | 19:01–19:40 | Repaso del día 1 y quiz de entrada |
| M16 | 19:41–20:20 | Encapsulamiento: modificadores de acceso, getters y setters |
| — | 20:20–20:30 | Pausa |
| M17 | 20:31–21:10 | Live coding: `Cliente` encapsulado y validación de RUT |
| M18 | 21:11–21:50 | Taller: clase `Sitio` |
| M19 | 21:51–~22:10 | Commit y ticket de salida |

## 1. El problema del día 1

Con atributos `public`, cualquiera escribe `cliente.email = "sin-arroba"` y el objeto queda inválido. La clase no puede defenderse.

## 2. Encapsulamiento

| Modificador | ¿Quién lo ve? |
|---|---|
| `private` | Solo la misma clase |
| (sin modificador) | Clases del mismo paquete |
| `protected` | Paquete + subclases (día 4) |
| `public` | Todos |

Regla del curso: **atributos `private`, métodos de acceso `public`**.

## 3. Getters y setters con validación

```java
public void setEmail(String email) {
    if (email == null || !email.contains("@") || !email.contains(".")) {
        throw new IllegalArgumentException("Email inválido: " + email);
    }
    this.email = email.trim().toLowerCase();
}
```

- El **getter** solo devuelve el valor.
- El **setter** valida y, si el dato es malo, lanza `IllegalArgumentException`. El valor anterior se conserva.
- `this.email` es el atributo; `email` es el parámetro.

## 4. El constructor usa los setters

```java
public Cliente(String rut, String nombre, String email, String telefono) {
    setRut(rut);
    setNombre(nombre);
    setEmail(email);
    setTelefono(telefono);
}
```

Así la validación vive en un solo lugar y **ningún `Cliente` nace inválido**.

## 5. Validación de RUT (módulo 11)

`Cliente.esRutValido(String)` es un método `static`: pertenece a la clase y no necesita un objeto. Limpia puntos, revisa el formato `12345678-5` y calcula el dígito verificador multiplicando de derecha a izquierda por 2, 3, 4, 5, 6, 7, 2, 3…

## 6. `toString()`

Sobrescribir `toString()` permite imprimir el objeto directamente: `System.out.println(ana)`.

## 7. Nueva clase: `Sitio`

Atributos: `codigo`, `nombre`, `capacidad` (1 a 12), `tarifaBaseNoche` (> 0). Métodos: `calcularTarifaNoche()` y `admite(int personas)`.

Ejecuta `Main`: verás los intentos inválidos rechazados y los objetos intactos.

## Ejercicio propuesto

1. Agrega a `Sitio` el atributo `descripcion` (opcional, máximo 120 caracteres).
2. Valida en `Cliente` que el teléfono, si viene, tenga al menos 9 dígitos.
3. Crea tres sitios y muéstralos con `toString()`.

## Ticket de salida

1. ¿Por qué los atributos van `private`?
2. ¿Qué gana el constructor al llamar a los setters?
3. ¿Qué pasa con el valor anterior cuando un setter lanza una excepción?

---
[← Índice](../README.md) · [Día 1](dia01.md) · [Día 3](dia03.md)
