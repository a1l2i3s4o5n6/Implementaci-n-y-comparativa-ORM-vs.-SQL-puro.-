# Comparativa: JDBC vs Spring Data JPA

## Entorno de prueba

- **SO**: Windows 11
- **Java**: OpenJDK 21.0.11 (Temurin)
- **PostgreSQL**: 18.4 en puerto 5433
- **Base de datos**: `taller_orm` con tabla `producto` (100 registros)
- **Medicion**: `System.nanoTime()` en operacion `listar()` (100 registros)

---

## Tiempos medidos

| Operacion | JDBC (ns) | Spring Data JPA (ns) |
|-----------|-----------|----------------------|
| Listar (100 registros) | 923 290 200 | 163 411 000 |
| Listar despues de cambios | 73 832 300 | 10 051 900 |

> **Nota**: El primer listar en JDBC es mas lento porque incluye la creacion de la conexion. El segundo listar es mas representativo porque ya existe la conexion. En JPA, HikariCP mantiene un pool de conexiones activo.

---

## Tabla comparativa

| Criterio | JDBC | Spring Data JPA |
|---|---|---|
| **Lineas de codigo** | ~165 (Conexion + Producto + ProductoDAO + SqlInjectionDemo) | ~91 (Entity + Repository + Application) |
| **Tiempo de consulta (listar 100 registros, segunda ejecucion)** | 73 832 300 ns (~74 ms) | 10 051 900 ns (~10 ms) |
| **Facilidad de mantenimiento** | Baja - Cada operacion requiere SQL manual, gestion manual de conexiones y ResultSet | Alta - Solo se define la interfaz Repository, Spring genera las consultas automaticamente |
| **Prevencion SQL Injection** | PreparedStatement (manual, obliga a usar bind parameters explicitamente) | Automatica mediante consultas parametrizadas generadas por Hibernate |
| **Dependencias externas** | Solo el driver PostgreSQL (1 JAR) | Spring Boot + Spring Data JPA + Hibernate + HikariCP + driver PostgreSQL (~50+ JARs) |
| **Configuracion** | Clase manual con URL, usuario, password | application.properties (declarativa) |
| **Conexion a BD** | Se abre y cierra en cada operacion (try-with-resources) | Pool de conexiones (HikariCP) reutilizable |
| **Escritura de SQL** | Siempre - cada consulta es SQL explicito | Nunca - el framework genera el SQL |

---

## Ejemplo de SQL Injection

### Codigo vulnerable (JDBC sin PreparedStatement)

```java
String nombre = "' OR '1'='1";
String sql = "SELECT * FROM producto WHERE nombre='" + nombre + "'";
// Resultado: SELECT * FROM producto WHERE nombre='' OR '1'='1'
// Devuelve TODOS los registros (100 de 100)
```

### Codigo seguro (JDBC con PreparedStatement)

```java
String sql = "SELECT * FROM producto WHERE nombre = ?";
PreparedStatement ps = con.prepareStatement(sql);
ps.setString(1, nombre);
// Resultado: SELECT * FROM producto WHERE nombre = ''' OR ''1''=''1'
// Devuelve 0 registros - la inyeccion no funciona
```

### Como Spring Data JPA lo evita

```java
// En la interfaz Repository:
List<Producto> findByNombre(String nombre);

// Hibernate genera automaticamente:
// SELECT * FROM producto WHERE nombre = ?
// Los parametros siempre se pasan de forma segura
```

---

## Conclusiones

1. **JDBC** es ideal para entender como funciona la conexion a bases de datos a bajo nivel
2. **Spring Data JPA** reduce significativamente el codigo y aumenta la productividad
3. En este ejemplo, **JPA es ~7x mas rapido** en la segunda consulta porque HikariCP reutiliza conexiones mientras que JDBC abre una nueva conexion en cada llamada
4. Ambos protegen contra SQL Injection cuando se usan correctamente, pero JPA lo hace automaticamente
