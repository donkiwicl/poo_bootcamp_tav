# Día 14
## JDBC y patrón DAO

Camping Bosque Nativo · DSY1102 Bootcamp TAV

<span class="small">Equivale a la semana 14 · Rama `dia14`</span>

---

## Preparación

1. Ejecutar `01_crear.sql` y `02_datos.sql`
2. Configurar `db.properties`
3. Recargar Maven
4. Ejecutar `PruebaSitioDAO`

---

## db.properties

```properties
motor=mysql

mysql.url=jdbc:mysql://localhost:3306/camping_bosque_nativo
mysql.usuario=root
mysql.clave=

oracle.url=jdbc:oracle:thin:@localhost:1521/XEPDB1
oracle.usuario=camping
oracle.clave=camping
```

---

## JDBC

| | |
|---|---|
| Connection | conexión |
| PreparedStatement | SQL con `?` |
| ResultSet | filas |
| SQLException | errores |

---

## Leer

```java
try (Connection cn = ConexionBD.getConexion();
     PreparedStatement ps = cn.prepareStatement(
             "SELECT * FROM sitio WHERE codigo = ?")) {
    ps.setString(1, codigo);
    try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
            String nombre = rs.getString("nombre");
        }
    }
}
```

---

## Escribir

```java
try (Connection cn = ConexionBD.getConexion();
     PreparedStatement ps = cn.prepareStatement(SQL_INSERTAR)) {
    ps.setString(1, s.getCodigo());
    ps.setString(2, s instanceof Cabana ? "CABANA" : "CARPA");
    ps.setString(3, s.getNombre());
    ...
    ps.executeUpdate();
}
```

---

## ⚠ Inyección SQL

```java
// NUNCA
"SELECT * FROM sitio WHERE codigo = '" + codigo + "'"

// SIEMPRE
"SELECT * FROM sitio WHERE codigo = ?"
ps.setString(1, codigo);
```

---

## Patrón DAO

> Una clase por tabla con todo su SQL.

| Método | SQL |
|---|---|
| listar | SELECT |
| buscar | SELECT … WHERE |
| insertar | INSERT |
| actualizar | UPDATE |
| eliminar | DELETE |

---

## Fila → objeto

```java
private Sitio mapear(ResultSet rs) throws SQLException {
    if ("CABANA".equals(rs.getString("tipo"))) {
        return new Cabana(codigo, nombre, capacidad, tarifa,
                rs.getInt("dormitorios"), rs.getBoolean("con_cocina"));
    }
    return new SitioCarpa(codigo, nombre, capacidad, tarifa,
            rs.getString("tipo_suelo"), ...);
}
```

Constructor → **vuelve a validar**

---

## Objeto → columnas

```java
if (s instanceof SitioCarpa c) {
    ps.setString(desde, c.getTipoSuelo());
    ps.setInt(desde + 1, c.isConSombra() ? 1 : 0);
    ...
    ps.setNull(desde + 3, Types.INTEGER);   // dormitorios
}
```

---

## Errores típicos

| Mensaje | Causa |
|---|---|
| No suitable driver | falta driver |
| Communications link failure | motor apagado |
| Access denied / ORA-01017 | credenciales |
| Unknown database / ORA-00942 | falta 01_crear.sql |

---

## Ticket de salida

1. ¿Para qué sirven los `?`
2. ¿Qué gana la app con un DAO?
3. ¿Por qué `mapear` usa el constructor?
