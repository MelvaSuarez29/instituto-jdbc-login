<div align="center">
  <h1 style="border-bottom: none; margin-bottom: 0;">Escuela Politécnica Nacional - EPN</h1>
  <h2 style="border-bottom: none; margin-top: 0; margin-bottom: 0;">Escuela de Formación de Tecnólogos - ESFOT</h2>
  <h3 style="margin-top: 10px;">Sistema académico con login</h3>
  <h3 style="margin-top: 10px;">Instituto JDBC Login</h3>
</div>

> **Estudiante:** Melva Patricia Suarez C.  
> **Asignatura:** Programación Orientada a Objetos  
> **Lenguaje:** Java (JDK 21 o superior · probado en JDK 21)  
> **Tecnologías:** Java · JDBC · MySQL 8 · IntelliJ IDEA

> Toda la aplicación se ejecuta en consola con `Scanner`. No tiene interfaz gráfica, web ni móvil.

## 1. Descripción y alcance

Este proyecto amplía el sistema **Instituto** de los talleres anteriores (estudiantes y asignaturas) con:

- **Autenticación:** inicio de sesión con usuario y contraseña verificados contra MySQL.
- **Autorización por perfil:** el menú y las operaciones disponibles dependen del perfil recuperado de la base de datos, no de una elección del usuario.
- **Registro de calificaciones:** una nota sobre 10 por estudiante y asignatura.
- **Cierre de sesión:** ambos perfiles pueden cerrar sesión e ingresar con otra cuenta.

Se conservan las clases `Estudiante`, `Asignatura` y sus DAO. Los métodos `consultarEstudiantes()` y `consultarAsignaturas()` siguen disponibles. Existe una única clase de conexión (`conectorMysql`).

## 2. Requisitos

| Componente | Versión / detalle |
|---|---|
| JDK | 21 o superior |
| IDE | IntelliJ IDEA |
| MySQL | **8.0.16 o posterior** (necesario para que se apliquen las restricciones `CHECK`) |
| phpMyAdmin | Para ejecutar el script SQL y verificar los datos |
| Driver | MySQL Connector/J |

## 3. Estructura del proyecto

```
Instituto/
├── evidencias/
│   └── (capturas de las pruebas)
├── schemas/
│   └── Diagrama_instituto.png
├── sql/
│   └── instituto.sql
├── src/
│   ├── conexiones/
│   │   └── conectorMysql.java
│   ├── modelos/
│   │   ├── Asignatura.java 
│   │   ├── Estudiante.java
│   │   ├── Nota.java 
│   │   └── Usuario.java
│   ├── dao/
│   │   ├── AsignaturaDAO.java
│   │   ├── EstudianteDAO.java
│   │   ├── NotaDAO.java 
│   │   └── UsuarioDAO.java
│   └── Main.java
├── .gitignore
└── README.md

```

## 3.1 Diagrama de clases
## 📐 Arquitectura y Diagrama UML

> A continuación se presenta el diagrama de clases que modela la arquitectura del sistema.   
> El diseño sigue un patrón por capas para separar las responsabilidades:  
> Diagrama [Instituto](diagram/Diagrama_instituto.png)

```mermaid
classDiagram
    direction LR
 
    namespace conexiones {
        class conectorMysql {
            -String url
            -String usuario
            -String contrasena
            +conectar() Connection
        }
    }
 
    namespace modelos {
        class Usuario {
            -int id
            -int estudianteId
            -String usuario
            -String perfil
            +getId() int
            +getUsuario() String
            +getPerfil() String
            +getEstudianteId() int
        }
        class Nota {
            -int estudianteId
            -int asignaturaId
            -double calificacion
            +getEstudianteId() int
            +getAsignaturaId() int
            +getCalificacion() double
        }
        class Estudiante
        class Asignatura
    }
 
    namespace dao {
        class UsuarioDAO {
            -conectorMysql mysql
            +login(String usuario, String contrasena) Usuario
        }
        class NotaDAO {
            -conectorMysql mysql
            +insertarNota(Nota nota, Usuario usuario) void
            +consultarMisNotas(Usuario usuario) void
            +consultarTodasNotas(Usuario usuario) void
        }
        class EstudianteDAO {
            +consultarEstudiantes() void
        }
        class AsignaturaDAO {
            +consultarAsignaturas() void
        }
    }
 
    class Main {
        +main(String[] args) void$
        +menuEstudiante(Scanner t, Usuario u) void$
        +menuProfesor(Scanner t, Usuario u) void$
    }
 
    %% Dependencias de conexión
    UsuarioDAO --> conectorMysql : usa
    NotaDAO --> conectorMysql : usa
    EstudianteDAO ..> conectorMysql : usa
    AsignaturaDAO ..> conectorMysql : usa
 
    %% Creación y uso de modelos
    UsuarioDAO ..> Usuario : crea
    NotaDAO ..> Nota : recibe
    NotaDAO ..> Usuario : valida perfil y sesión
    EstudianteDAO ..> Estudiante : consulta
    AsignaturaDAO ..> Asignatura : consulta
 
    %% Presentación
    Main ..> UsuarioDAO : login
    Main ..> NotaDAO : notas
    Main ..> EstudianteDAO : lista
    Main ..> AsignaturaDAO : lista
    Main ..> Usuario : sesión
    Main ..> Nota : crea
 
    %% Relación entre modelos (por clave foránea)
    Usuario "0..1" ..> "1" Estudiante : estudianteId
    Nota "*" ..> "1" Estudiante : estudianteId
    Nota "*" ..> "1" Asignatura : asignaturaId
```


| Paquete | Responsabilidad |
|---|---|
| `conexiones` | Conexión a MySQL mediante JDBC, con credenciales tomadas de variables de entorno. |
| `modelos` | Clases del dominio: `Estudiante`, `Asignatura`, `Usuario` (sesión, sin contraseña) y `Nota`. |
| `dao` | Acceso a datos con `PreparedStatement` y `try-with-resources`. |
| (raíz) `Main` | Menús de consola: inicio de sesión, menú de estudiante y menú de profesor. |

## 4. Base de datos

Base de datos: **`instituto`**. El script completo está en [`sql/instituto.sql`](sql/instituto.sql) e incluye las **cuatro tablas en orden de dependencia** y datos ficticios:

1. `estudiantes`
2. `asignaturas`
3. `usuarios` (depende de `estudiantes`)
4. `notas` (depende de `estudiantes`, `asignaturas` y `usuarios`)

### Relaciones

- `estudiantes` 1 : N `notas`
- `asignaturas` 1 : N `notas`
- `usuarios` (profesor) 1 : N `notas`
- `estudiantes` 1 : 0..1 `usuarios`

### Tablas nuevas de este taller

```sql
USE instituto;

CREATE TABLE IF NOT EXISTS usuarios (
  id INT AUTO_INCREMENT PRIMARY KEY,
  usuario VARCHAR(50) NOT NULL UNIQUE,
  contrasena VARCHAR(255) NOT NULL,
  perfil ENUM('ESTUDIANTE','PROFESOR') NOT NULL,
  estudiante_id INT UNIQUE,
  FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
  CHECK ((perfil='ESTUDIANTE' AND estudiante_id IS NOT NULL)
      OR (perfil='PROFESOR' AND estudiante_id IS NULL))
);

CREATE TABLE IF NOT EXISTS notas (
  id INT AUTO_INCREMENT PRIMARY KEY,
  estudiante_id INT NOT NULL,
  asignatura_id INT NOT NULL,
  profesor_id INT NOT NULL,
  calificacion DECIMAL(4,2) NOT NULL,
  FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
  FOREIGN KEY (asignatura_id) REFERENCES asignaturas(id),
  FOREIGN KEY (profesor_id) REFERENCES usuarios(id),
  CHECK (calificacion BETWEEN 0 AND 10),
  UNIQUE (estudiante_id, asignatura_id)
);
```

### Cómo cargar el script

1. Abrir **phpMyAdmin** y seleccionar (o crear) la base `instituto`.
2. Abrir la pestaña **SQL**, pegar el contenido de `sql/instituto.sql` y ejecutar **una sola vez**.
3. Verificar con:

```sql
SELECT * FROM estudiantes;
SELECT * FROM asignaturas;
SELECT id, usuario, perfil, estudiante_id FROM usuarios;
```

> **Importante:** los `estudiante_id` de las cuentas `ana` y `luis` deben coincidir con los ID reales de Ana y Luis en la tabla `estudiantes`. Si no son 1 y 2, ajustar el `INSERT` de `usuarios`.

## 5. Instalación del driver MySQL Connector/J

1. Descargar **Connector/J** (opción *Platform Independent*) desde <https://dev.mysql.com/downloads/connector/j/> y extraer el `.jar`.
2. Copiar el archivo a la carpeta `lib/` del proyecto (ej. `lib/mysql-connector-j-8.x.x.jar`).
3. En IntelliJ IDEA: **File > Project Structure > Libraries > `+` > Java**, seleccionar el `.jar` y confirmar con **OK**.

## 6. Variables de entorno

Para no exponer credenciales en el código, `conectorMysql` lee el usuario y la contraseña de MySQL desde el entorno:

```java
private String url = "jdbc:mysql://127.0.0.1:3306/instituto";
private String usuario = System.getenv("MYSQL_USER");
private String contrasena = System.getenv("MYSQL_PASSWORD");
```

| Variable | Descripción |
|---|---|
| `MYSQL_USER` | Usuario local de MySQL |
| `MYSQL_PASSWORD` | Contraseña local de MySQL |

**Configuración en IntelliJ IDEA:** `Run > Edit Configurations > (seleccionar Main) > Environment variables` y escribir:

```
MYSQL_USER=tu_usuario;MYSQL_PASSWORD=tu_contraseña
```

## 7. Ejecución

1. Iniciar el servidor MySQL y verificar que la base `instituto` esté cargada.
2. Abrir el proyecto en IntelliJ IDEA y comprobar que el driver está agregado.
3. Definir `MYSQL_USER` y `MYSQL_PASSWORD` en la configuración de ejecución.
4. Ejecutar `Main.java` (`Run > Run 'Main'`).

Pantalla inicial:

```
--- INSTITUTO ---
1. Iniciar sesion | 2. Salir
```

## 8. Cuentas de prueba

Todas son **ficticias** y solo sirven para pruebas locales.

| Usuario | Contraseña | Perfil | Estudiante asociado |
|---|---|---|---|
| `ana` | `ana123` | ESTUDIANTE | Ana |
| `luis` | `luis123` | ESTUDIANTE | Luis |
| `profesor` | `profe123` | PROFESOR | — |

```sql
INSERT INTO usuarios (usuario, contrasena, perfil, estudiante_id)
VALUES ('ana',      SHA2('ana123',256),   'ESTUDIANTE', 1),
       ('luis',     SHA2('luis123',256),  'ESTUDIANTE', 2),
       ('profesor', SHA2('profe123',256), 'PROFESOR',   NULL);
```

## 9. Permisos por perfil

| Operación | ESTUDIANTE | PROFESOR |
|---|:---:|:---:|
| Consultar **sus propias** notas | ✅ | ❌ |
| Consultar estudiantes | ❌ | ✅ |
| Consultar asignaturas | ❌ | ✅ |
| Registrar notas | ❌ | ✅ |
| Consultar **todas** las notas | ❌ | ✅ |
| Cerrar sesión | ✅ | ✅ |

Reglas de diseño:

- El filtro de `consultarMisNotas` usa el **ID de la sesión** (`usuario.getEstudianteId()`); nunca se pide un ID al estudiante.
- El profesor que registra la nota se obtiene de la **sesión** (`usuario.getId()`); no se selecciona por teclado.
- Cada método del DAO valida el perfil y responde `Acceso denegado` si no corresponde.

---
> ***Autor:** Melva Suarez*  
> ***Link repositorio:** [Instituto](https://github.com/MelvaSuarez29/instituto-jdbc-login.git)*   
> El siguiente proyecto se realizó con fines académicos e implementa autenticación por usuario y contraseña, autorización por perfil (estudiante y profesor) y registro de calificaciones en consola con Java, JDBC y MySQL. 
> No incluye datos ni credenciales reales. 
> El promedio anterior de los estudiantes no se actualiza en este taller.