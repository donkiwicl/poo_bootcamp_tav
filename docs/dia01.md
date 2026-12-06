# Día 1 · Entorno, Git y repaso de sintaxis Java

**Equivale a la semana 1** · Rama: `dia01` · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=01)

## Objetivo

Al terminar la clase tendrás el entorno funcionando, sabrás clonar el repositorio del curso y moverte entre los días con Git, y habrás repasado la sintaxis básica de Java creando el primer objeto del caso: `Cliente`.

## Cronograma de la clase

| Módulo | Horario | Actividad |
|---|---|---|
| M15 | 19:01–19:40 | Presentación del bootcamp, reglas, evaluaciones y el caso Camping Bosque Nativo |
| M16 | 19:41–20:20 | Entorno: JDK 21, IDE, Maven. Git y GitHub básico |
| — | 20:20–20:30 | Pausa |
| M17 | 20:31–21:10 | Live coding: variables, condicionales y ciclos con el cálculo de una estadía |
| M18 | 21:11–21:50 | Primera clase del caso: `Cliente`. Ejercicio guiado |
| M19 | 21:51–~22:10 | Commit, ticket de salida |

## 1. Entorno

Verifica en una terminal:

```bash
java -version   # debe decir 21.x
git --version
```

Abre el proyecto en el IDE como **proyecto Maven** (abre la carpeta que contiene `pom.xml`). Si el IDE pregunta por el JDK, elige el 21.

## 2. Git en 5 comandos

| Comando | Para qué sirve |
|---|---|
| `git clone <url>` | Descargar el repositorio por primera vez |
| `git status` | Ver qué archivos cambiaste |
| `git add .` | Preparar los cambios para guardarlos |
| `git commit -m "mensaje"` | Guardar una versión con un mensaje |
| `git push` | Subir tus commits a GitHub |

Y para este curso: `git checkout dia01` te lleva a la rama con el código del día 1; `git checkout main` te devuelve a la última versión. Cuando se publique un día nuevo, ejecuta antes `git fetch origin`.

> Si vas a escribir tu propio código, hazlo en **tu** repositorio, no en éste. Este repositorio es de consulta.

## 3. Estructura del proyecto

```
poo_bootcamp_tav/
├── pom.xml                          configuración Maven (Java 21)
├── docs/                            guías de cada clase
└── src/main/java/cl/duoc/camping/
    ├── Main.java                    punto de entrada
    └── modelo/
        └── Cliente.java             primera clase del caso
```

- **Paquete** (`package cl.duoc.camping`): carpeta que agrupa clases relacionadas.
- `modelo`: aquí vivirán las clases del negocio (Cliente, Sitio, Reserva…).

## 4. Repaso de sintaxis con el caso (`Main.java`)

Calculamos cuánto cuesta una estadía en el camping:

- **Variables y tipos**: `String`, `int`, `boolean`.
- **Condicional**: si hay más personas que la capacidad del sitio, se rechaza; si es temporada alta, la noche sube 20 %.
- **Ciclo `for`**: muestra el detalle noche a noche y acumula el total.

Ejecuta `Main` y verifica que la salida termine en `Total estadía: $64800`.

## 5. Primer objeto: `Cliente`

```java
Cliente cliente = new Cliente("12.345.678-5", "Ana Pérez", "ana@correo.cl", "+56 9 1234 5678");
cliente.mostrarDatos();
```

- **Clase**: el molde (`Cliente.java`).
- **Objeto**: un cliente concreto creado con `new`.
- **Constructor**: el método que recibe los datos al crear el objeto.
- **Método**: una acción del objeto (`mostrarDatos()`).

Al final de `Main` hay un problema a propósito: como los atributos son `public`, cualquiera puede dejar el email sin `@` o el rut vacío. **Eso lo resolvemos el día 2 con encapsulamiento.**

## Ejercicio propuesto

1. Agrega una variable `descuentoNochesLargas`: si la estadía es de 5 noches o más, aplica 10 % de descuento al total.
2. Crea un segundo `Cliente` y muéstralo.
3. Agrega a `Cliente` un método `saludar()` que imprima `Bienvenido/a al Camping Bosque Nativo, <nombre>`.

## Ticket de salida

Responde en una línea cada una:

1. ¿Qué diferencia hay entre una clase y un objeto?
2. ¿Qué comando de Git usas para cambiarte a la rama del día 1?
3. ¿Qué problema tiene que los atributos de `Cliente` sean `public`?

---
[← Índice](../README.md) · Siguiente: Día 2 (próximamente)
