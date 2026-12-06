# Día 14 · JDBC y patrón DAO

**Equivale a la semana 14** · Rama: `dia14` · [Presentación](https://donkiwicl.github.io/poo_bootcamp_tav/slides/index.html?dia=14)

## Objetivo

Conectar Java con la base de datos usando JDBC y encapsular todo el SQL de la tabla `sitio` en un DAO. Hoy se prueba por consola; mañana se conecta a JavaFX.

## Cronograma de la clase

| Módulo | Horario | Actividad |
|---|---|---|
| M15 | 19:01–19:40 | Repaso de SQL y quiz de entrada |
| M16 | 19:41–20:20 | JDBC: conexión, `PreparedStatement`, `ResultSet` |
| — | 20:20–20:30 | Pausa |
| M17 | 20:31–21:10 | Live coding: `ConexionBD` y `SitioDAO` |
| M18 | 21:11–21:50 | Taller: probar el CRUD con `PruebaSitioDAO` |
| M19 | 21:51–~22:10 | Commit y ticket de salida |

## 1. Preparación

1. Ejecuta `sql/mysql/01_crear.sql` y `02_datos.sql` (o los de `sql/oracle/`).
2. Abre `src/main/resources/db.properties`, elige el motor y ajusta usuario y clave:

```properties
motor=mysql
mysql.url=jdbc:mysql://localhost:3306/camping_bosque_nativo
mysql.usuario=root
mysql.clave=
```

3. El `pom.xml` ya trae los dos drivers: `mysql-connector-j` y `ojdbc11`. Recarga Maven.
4. Ejecuta `app.PruebaSitioDAO` desde el IDE.

## 2. JDBC en cuatro piezas

| Pieza | Qué es |
|---|---|
| `Connection` | La conexión abierta con el motor |
| `PreparedStatement` | Una sentencia SQL con `?` para los valores |
| `ResultSet` | Las filas que devolvió un `SELECT` |
| `SQLException` | Cualquier error de base de datos (checked) |

```java
try (Connection cn = ConexionBD.getConexion();
     PreparedStatement ps = cn.prepareStatement("SELECT * FROM sitio WHERE codigo = ?")) {
    ps.setString(1, codigo);
    try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) { ... rs.getString("nombre") ... }
    }
}
```

- `executeQuery()` para `SELECT`; `executeUpdate()` para `INSERT`, `UPDATE`, `DELETE`.
- Los `?` se numeran desde 1.
- `try-with-resources` cierra conexión, sentencia y resultado aunque falle algo.

> **Nunca** armes el SQL concatenando texto (`"... WHERE codigo = '" + codigo + "'"`). Con `?` el driver escapa los valores y se evita la **inyección SQL**.

## 3. `ConexionBD`

Lee `db.properties` una sola vez y entrega conexiones del motor configurado. Cambiar de MySQL a Oracle es cambiar `motor=oracle`: **ningún DAO cambia**.

## 4. Patrón DAO

> Una clase por tabla que concentra todo su SQL. El resto de la aplicación solo ve objetos.

| Método | SQL |
|---|---|
| `listar()` | `SELECT * FROM sitio ORDER BY codigo` |
| `buscar(codigo)` | `SELECT ... WHERE codigo = ?` |
| `insertar(sitio)` | `INSERT ...` |
| `actualizar(sitio)` | `UPDATE ... WHERE codigo = ?` |
| `eliminar(codigo)` | `DELETE ... WHERE codigo = ?` |

## 5. Herencia ↔ tabla

- **Leer** (`mapear`): la columna `tipo` decide si se crea `Cabana` o `SitioCarpa`. Se usa el **constructor**, así las validaciones del modelo vuelven a aplicarse (a diferencia de Gson).
- **Escribir** (`asignarColumnasDeSubclase`): `instanceof` decide qué columnas llenar; las que no aplican van con `setNull`.
- Los booleanos se envían como `1`/`0`, que sirve para `BOOLEAN` de MySQL y `NUMBER(1)` de Oracle.

## 6. Errores típicos

| Mensaje | Causa |
|---|---|
| `No suitable driver found` | Falta el driver en el `pom.xml` o no se recargó Maven |
| `Communications link failure` / `IO Error` | El motor no está encendido o la URL es incorrecta |
| `Access denied` / `ORA-01017` | Usuario o clave |
| `Unknown database` / `ORA-00942` | No se ejecutó `01_crear.sql` |
| Error de FK al eliminar | El sitio tiene reservas |

## Ejercicio propuesto

1. Crea `ClienteDAO` con `listar`, `buscar`, `insertar`.
2. Agrega a `SitioDAO` el método `listarPorTipo(String tipo)`.
3. Cambia `motor` a la otra base de datos y verifica que la prueba funcione sin tocar el código.

## Ticket de salida

1. ¿Para qué sirven los `?` en un `PreparedStatement`?
2. ¿Qué gana la aplicación al concentrar el SQL en un DAO?
3. ¿Por qué `mapear` usa el constructor en lugar de crear el objeto vacío?

---
[← Índice](../README.md) · [Día 13](dia13.md) · [Día 15](dia15.md)
