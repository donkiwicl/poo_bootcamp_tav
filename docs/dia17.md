# Día 17 · Repaso y recuperativo

**Equivale a la semana 17** · Rama: `dia17` · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=17)

Según la programación de la asignatura, la semana 17 se destina a repasos y recuperativos.

## Cronograma de la clase

| Módulo | Horario | Quien rinde recuperativo | El resto del curso |
|---|---|---|---|
| M15–M17 | 19:01–21:00 | **Recuperativo** (120 minutos continuos) | Repaso guiado y trabajo en el EFT |
| — | 21:00–21:10 | Pausa | Pausa |
| M18–M19 | 21:10–~22:10 | Dudas finales del EFT | Dudas finales del EFT |

## Recuperativo

- 120 minutos, individual.
- Integra las tres unidades.
- Las mismas recomendaciones de las EP: leer completo, compilar seguido, entregar lo que compile.

## Repaso: el caso completo

Usa el [mapa del caso](mapa-del-caso.md): cada concepto con el día y el archivo donde está.

Recorrido sugerido por capas:

1. **Modelo** (`modelo/`): abre `Sitio`, `SitioCarpa`, `Cabana`, `ConServicioElectrico` y `Reserva`. Explica en voz alta qué valida cada setter y qué hace cada método sobrescrito.
2. **Vista y controlador** (`vista/`, `controlador/`): sigue un clic en "Agregar" desde el FXML hasta el modelo.
3. **Persistencia** (`dao/`, `sql/`): sigue el mismo clic hasta el `INSERT`.

### Preguntas de repaso (sirven también para la defensa)

1. ¿Qué pasa si intento crear un `Cliente` con un RUT inválido? ¿Dónde se detecta?
2. ¿Por qué `Sitio` es abstracta y no una clase normal?
3. ¿Qué diferencia hay entre `ConServicioElectrico` y `Sitio`? ¿Por qué una es interfaz y la otra clase?
4. ¿Qué hace `PropertyValueFactory("codigo")`?
5. ¿Por qué los datos viven en `DatosCamping` y no en los controladores?
6. ¿Qué evita usar `?` en las consultas SQL?
7. ¿Por qué el controlador escribe primero en la base de datos y luego en la lista?
8. ¿Cómo se guarda la herencia en la tabla `sitio`?

## Entrega del EFT

Vence el **sábado de esta semana a las 11:59 AM**. Revisa antes de entregar:

- [ ] El proyecto compila y abre desde cero (clona tu repo en otra carpeta y pruébalo).
- [ ] Incluye el script SQL de creación y datos de prueba.
- [ ] `db.properties` con valores de ejemplo (no tu clave personal).
- [ ] README con: integrantes, descripción del caso, cómo ejecutarlo.
- [ ] Commits de ambos integrantes.
- [ ] Documento del caso según lo solicitado.

---
[← Índice](../README.md) · [Día 16](dia16.md) · [Día 18](dia18.md)
