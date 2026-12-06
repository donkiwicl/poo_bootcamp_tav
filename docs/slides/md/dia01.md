# Día 1
## Entorno, Git y repaso de Java

Camping Bosque Nativo · DSY1102 Bootcamp TAV

<span class="small">Equivale a la semana 1</span>

---

## ¿Qué es este bootcamp?

- 18 clases = 18 semanas del semestre regular
- 1 caso que crece todos los días: **Camping Bosque Nativo**
- 1 repositorio con una **rama por día**
- 3 pruebas (EP1, EP2, EP3) + EFT en parejas con defensa

---

## Horario de cada clase

| Bloque | Horario |
|---|---|
| M15–M16 | 19:01–20:20 |
| Pausa | 20:20–20:30 |
| M17–M19 | 20:31–~22:10 |

En días de prueba: evaluación 19:01–21:00, pausa 21:00–21:10.

Entregas: **sábado de la semana a las 11:59**.

---

## Ruta del bootcamp

| Unidad | Días | Tema | Evaluación |
|---|---|---|---|
| 1 | 1–6 | POO en Java | EP1 (día 6) |
| 2 | 7–11 | JavaFX + MVC | EP2 (día 11) |
| 3 | 12–16 | JSON, SQL, JDBC, DAO | EP3 (día 16) |
| — | 17–18 | Repaso y EFT | Recuperativo · Defensa |

---

## El caso: Camping Bosque Nativo

El camping arrienda **sitios para carpa** y **cabañas** en verano.

Necesita un sistema para administrar:

- Clientes
- Sitios (carpa / cabaña)
- Reservas

Cada clase agregamos una pieza.

---

## Entorno

```bash
java -version   # 21.x
git --version
```

- JDK 21
- IDE con soporte Maven
- Abrir la carpeta que contiene `pom.xml`

---

## Git en 5 comandos

| Comando | Uso |
|---|---|
| `git clone <url>` | Descargar el repo |
| `git status` | Ver cambios |
| `git add .` | Preparar cambios |
| `git commit -m "..."` | Guardar versión |
| `git push` | Subir a GitHub |

---

## Ramas del curso

```bash
git clone https://github.com/donkiwicl/poo_bootcamp_tav.git
cd poo_bootcamp_tav
git fetch origin
git checkout dia01     # código del día 1
git checkout main      # última versión
```

> Este repo es de consulta. Tu código va en **tu** repositorio.

---

## Repaso: variables y tipos

```java
String nombreCamping = "Bosque Nativo";
int capacidadSitio = 4;
int tarifaBaseNoche = 18000;
int noches = 3;
int personas = 3;
boolean temporadaAlta = true;
```

---

## Repaso: condicionales

```java
if (personas > capacidadSitio) {
    System.out.println("Error: el sitio admite máximo " + capacidadSitio);
    return;
}

int tarifaNoche = tarifaBaseNoche;
if (temporadaAlta) {
    tarifaNoche = (int) (tarifaBaseNoche * 1.2);   // +20 %
}
```

---

## Repaso: ciclos

```java
int total = 0;
for (int i = 1; i <= noches; i++) {
    total += tarifaNoche;
    System.out.println("Noche " + i + ": $" + tarifaNoche);
}
System.out.println("Total estadía: $" + total);   // $64800
```

---

## Primer objeto: Cliente

```java
public class Cliente {
    public String rut;
    public String nombre;
    public String email;
    public String telefono;

    public Cliente(String rut, String nombre, String email, String telefono) { ... }

    public void mostrarDatos() { ... }
}
```

```java
Cliente cliente = new Cliente("12.345.678-5", "Ana Pérez", "ana@correo.cl", "+56 9 1234 5678");
cliente.mostrarDatos();
```

---

## Clase vs objeto

- **Clase**: el molde → `Cliente`
- **Objeto**: un cliente concreto → `new Cliente(...)`
- **Constructor**: recibe los datos al crear
- **Método**: una acción → `mostrarDatos()`

---

## El problema (a propósito)

```java
cliente.email = "sin-arroba";
cliente.rut = "";
```

Con atributos `public`, cualquiera deja el objeto en un estado inválido.

**Mañana: encapsulamiento.**

---

## Ejercicio

1. Descuento de 10 % si la estadía es de 5 noches o más
2. Crea un segundo `Cliente` y muéstralo
3. Método `saludar()` en `Cliente`

---

## Ticket de salida

1. ¿Diferencia entre clase y objeto?
2. ¿Qué comando te cambia a la rama del día 1?
3. ¿Qué problema tienen los atributos `public`?
