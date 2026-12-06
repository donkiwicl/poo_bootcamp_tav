# Día 16
## EP3 + retro y avance EFT

Camping Bosque Nativo · DSY1102 Bootcamp TAV

<span class="small">Equivale a la semana 16</span>

---

## Hoy

| Horario | |
|---|---|
| 19:01–21:00 | **EP3** · 120 min continuos |
| 21:00–21:10 | Pausa |
| 21:10–~22:10 | Retro + avance EFT |

---

## Antes de empezar

- Motor encendido
- Script base ejecutado
- `db.properties` correcto
- Prueba de conexión OK

---

## De abajo hacia arriba

```text
tabla → ConexionBD → DAO → controlador
```

Prueba cada DAO por consola antes de la vista.

---

## Orden sugerido

| Min | Tarea |
|---|---|
| 0–10 | Leer |
| 10–30 | Script SQL |
| 30–45 | Conexión |
| 45–85 | DAO |
| 85–110 | Controlador |
| 110–120 | Entregar (proyecto + script) |

---

<!-- .slide: data-background="#1f5132" -->

# ⏱ EP3

## 19:01 – 21:00

---

## Retro: errores frecuentes

| Error | Solución |
|---|---|
| SQL con `+` | `?` + setString |
| Conexión abierta | try-with-resources |
| Columna mal escrita | igual al CREATE TABLE |
| executeQuery en INSERT | executeUpdate |
| Lista sin BD | primero la BD |
| Fecha como texto | Date.valueOf |

---

## Avance EFT · 5 min por pareja

1. Modelo
2. Una vista
3. Script + un DAO
4. Repo con commits de ambos

Entrega: **sábado de la semana del día 17, 11:59**
