# Día 2
## Clases, objetos y encapsulamiento

Camping Bosque Nativo · DSY1102 Bootcamp TAV

<span class="small">Equivale a la semana 2 · Rama `dia02`</span>

---

## Recordemos el problema

```java
cliente.email = "sin-arroba";
cliente.rut = "";
```

El objeto no puede defenderse.

---

## Encapsulamiento

> Ocultar los datos y exponer solo operaciones controladas.

| Modificador | Visible para |
|---|---|
| `private` | la clase |
| *(nada)* | el paquete |
| `protected` | paquete + subclases |
| `public` | todos |

---

## Regla del curso

- Atributos → `private`
- Getters → leen
- Setters → **validan** y modifican

---

## Setter con validación

```java
public void setEmail(String email) {
    if (email == null || !email.contains("@") || !email.contains(".")) {
        throw new IllegalArgumentException("Email inválido: " + email);
    }
    this.email = email.trim().toLowerCase();
}
```

Si el dato es malo → excepción y el valor anterior **se conserva**.

---

## `this`

```java
this.email = email;
//  ↑ atributo  ↑ parámetro
```

---

## El constructor reutiliza los setters

```java
public Cliente(String rut, String nombre, String email, String telefono) {
    setRut(rut);
    setNombre(nombre);
    setEmail(email);
    setTelefono(telefono);
}
```

Ningún `Cliente` nace inválido.

---

## Validar un RUT

```java
public static boolean esRutValido(String rut) {
    String limpio = rut.replace(".", "").trim().toUpperCase();
    if (!limpio.matches("\\d{7,8}-[\\dK]")) return false;
    // suma con multiplicadores 2..7 de derecha a izquierda
    // dv = 11 - (suma % 11)   → 11 = '0', 10 = 'K'
}
```

`static`: es de la clase, no del objeto.

---

## `toString()`

```java
@Override
public String toString() {
    return nombre + " (" + rut + ") - " + email;
}
```

```java
System.out.println(ana);
// Ana Pérez (12.345.678-5) - ana@correo.cl
```

---

## Nueva clase: Sitio

```java
public class Sitio {
    private String codigo;
    private String nombre;
    private int capacidad;        // 1 a 12
    private int tarifaBaseNoche;  // > 0

    public int calcularTarifaNoche() { return tarifaBaseNoche; }
    public boolean admite(int personas) { ... }
}
```

---

## Resultado

```text
--- Intentos inválidos ---
Rechazado: Email inválido: sin-arroba
Rechazado: RUT inválido: 12.345.678-9
Rechazado: La capacidad debe estar entre 1 y 12 personas

El cliente sigue intacto: Ana Pérez (12.345.678-5) - ana@correo.cl
```

---

## Ejercicio

1. `descripcion` opcional en `Sitio` (máx. 120 caracteres)
2. Teléfono con al menos 9 dígitos
3. Tres sitios impresos con `toString()`

---

## Ticket de salida

1. ¿Por qué `private`?
2. ¿Qué gana el constructor al usar setters?
3. ¿Qué pasa con el valor anterior si el setter falla?
