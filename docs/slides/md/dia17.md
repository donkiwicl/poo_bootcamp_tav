# Día 17
## Repaso y recuperativo

Camping Bosque Nativo · DSY1102 Bootcamp TAV

<span class="small">Equivale a la semana 17 · Rama `dia17`</span>

---

## Hoy

| Horario | Recuperativo | Resto |
|---|---|---|
| 19:01–21:00 | **Recuperativo** 120 min | Repaso + EFT |
| 21:00–21:10 | Pausa | Pausa |
| 21:10–~22:10 | Dudas EFT | Dudas EFT |

---

## El caso en capas

```text
modelo/        Cliente · Sitio · SitioCarpa · Cabana
               ConServicioElectrico · Reserva
excepciones/   ReservaInvalidaException
vista/         menu · sitios · reservas (FXML)
controlador/   Menu · Sitio · Reserva
datos/         DatosCamping (Singleton)
persistencia/  ArchivoJson
dao/           ConexionBD · SitioDAO · ClienteDAO · ReservaDAO
sql/           mysql · oracle
```

---

## Un clic, de punta a punta

```text
Botón "Agregar" (FXML, onAction="#onAgregar")
  → SitioController.onAgregar()
    → new SitioCarpa(...)        ← valida el modelo
    → sitioDAO.insertar(nuevo)   ← INSERT con ?
    → sitios.add(nuevo)          ← la tabla se actualiza sola
```

---

## Preguntas de repaso

1. ¿Dónde se detecta un RUT inválido?
2. ¿Por qué `Sitio` es abstracta?
3. ¿Interfaz o clase? ¿Por qué?
4. ¿Qué hace `PropertyValueFactory("codigo")`?

---

## Preguntas de repaso

5. ¿Por qué `DatosCamping`?
6. ¿Qué evita usar `?` en SQL?
7. ¿Por qué primero la BD?
8. ¿Cómo se guarda la herencia en tablas?

---

## Checklist entrega EFT

- Compila desde un clon limpio
- Script SQL incluido
- db.properties de ejemplo
- README del proyecto
- Commits de ambos

**Sábado de esta semana, 11:59**

---

## Mapa del caso

`docs/mapa-del-caso.md`

Cada concepto → día → archivo
