# Día 6 · EP1 + retro

**Equivale a la semana 6** · Rama: `dia06` (mismo código que `dia05`) · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=06)

## Cronograma de la clase

| Módulo | Horario | Actividad |
|---|---|---|
| M15–M17 | 19:01–21:00 | **EP1** (120 minutos continuos) |
| — | 21:00–21:10 | Pausa |
| M18–M19 | 21:10–~22:10 | Corrección guiada y retro |

## Indicaciones para la prueba

- Lee el enunciado completo antes de escribir código. Marca los requisitos.
- Arma primero el modelo (clases, atributos, constructores), luego la lógica, al final el menú.
- Compila seguido: un error a la vez es fácil de corregir; veinte al final, no.
- Entrega lo que compile. Un proyecto que no compila no se puede revisar.
- La entrega se hace por la plataforma indicada por el docente antes de las 21:00.

### Distribución sugerida del tiempo

| Minutos | Tarea |
|---|---|
| 0–10 | Leer, subrayar requisitos, bosquejar el diagrama de clases |
| 10–45 | Modelo: clase abstracta, subclases, interfaz, validaciones |
| 45–85 | Clase gestora con `ArrayList` y CRUD |
| 85–110 | Menú por consola y pruebas |
| 110–120 | Revisar, comprimir y entregar |

## Retro: lo que más se repite

| Error frecuente | Cómo se ve en el caso |
|---|---|
| Atributos `public` o sin validación | Día 2: `private` + setters que lanzan `IllegalArgumentException` |
| Constructor que no valida | Día 2: el constructor llama a los setters |
| Duplicar atributos en las subclases | Día 4: lo común va en `Sitio`, la subclase usa `super(...)` |
| Olvidar `@Override` o no implementar el método abstracto | Día 4: `calcularTarifaNoche()` en cada subclase |
| Implementar la interfaz pero no usarla | Día 5: `instanceof ConServicioElectrico` en `Reserva` |
| Devolver la lista interna del gestor | Día 3: `return new ArrayList<>(sitios);` |
| Menú que se cae con una letra | Día 3: `leerEntero` con `try/catch` |
| Búsqueda que compara `String` con `==` | Día 3: `equalsIgnoreCase` |

## Autoevaluación con la rúbrica

Para cada criterio pregúntate en qué nivel quedaste (100, 80, 60, 30 o 0) y qué te faltó para el siguiente. Anota los dos criterios más bajos: esos son tu foco antes de la unidad 2.

## Qué viene

Desde el día 7 el mismo modelo (`Cliente`, `Sitio`, `Reserva`) pasa a una interfaz gráfica con JavaFX. El modelo casi no cambia; lo que cambia es quién lo usa: la consola deja su lugar a las ventanas.

---
[← Índice](../README.md) · [Día 5](dia05.md) · [Día 7](dia07.md)
