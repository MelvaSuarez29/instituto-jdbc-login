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

> Toda la aplicación se ejecuta en consola con `Scanner`. 
> No tiene interfaz gráfica.

## Tabla de contenido

1. [Descripción y alcance](#1-descripción-y-alcance)
2. [Requisitos](#2-requisitos)
3. [Estructura del proyecto](#3-estructura-del-proyecto)
4. [Base de datos](#4-base-de-datos)
5. [Instalación del driver MySQL Connector/J](#5-instalación-del-driver-mysql-connectorj)
6. [Variables de entorno](#6-variables-de-entorno)
7. [Ejecución](#7-ejecución)
    - [7.1 Clonar el repositorio](#72-clonar-el-repositorio)
    - [7.2 Preparar la base de datos](#73-preparar-la-base-de-datos)
    - [7.3 Agregar el driver](#74-agregar-el-driver)
    - [7.4 Ejecutar con IntelliJ IDEA](#75-ejecutar-con-intellij-idea)
    - [7.5 Ejecutar desde la terminal](#76-ejecutar-desde-la-terminal-windows-macos-y-linux)
    - [7.6 Uso de la aplicación](#77-uso-de-la-aplicación)
8. [Cuentas de prueba](#8-cuentas-de-prueba)
9. [Permisos por perfil](#9-permisos-por-perfil)
10. [Resultados de las pruebas](#10-resultados-de-las-pruebas)
11. [Seguridad](#11-seguridad)
12. [Solución de problemas](#12-solución-de-problemas)

## 1. Descripción y alcance

Este proyecto amplía el sistema **Instituto** de los talleres anteriores (estudiantes y asignaturas) con:

- **Autenticación:** inicio de sesión con usuario y contraseña verificados contra MySQL.
- **Autorización por perfil:** el menú y las operaciones disponibles dependen del perfil recuperado de la base de datos, no de una elección del usuario.
- **Registro de calificaciones:** una nota sobre 10 por estudiante y asignatura.
- **Cierre de sesión:** ambos perfiles pueden cerrar sesión e ingresar con otra cuenta.

Se conservan las clases `Estudiante`, `Asignatura` y sus DAO. 
Los métodos `consultarEstudiantes()` y `consultarAsignaturas()` siguen disponibles. 
Existe una única clase de conexión (`conectorMysql`).

## 2. Requisitos

| Componente | Versión / detalle |
|---|---|
| JDK | 21 o superior |
| IDE | IntelliJ IDEA (opcional si se ejecuta desde la terminal) |
| MySQL | **8.0.16 o posterior** (necesario para que se apliquen las restricciones `CHECK`) |
| Gestor de Base de Datos | **MySQL Workbench** o **phpMyAdmin (XAMPP)** para ejecutar el script SQL y verificar los datos (opcional; también se puede usar la terminal de MySQL) |
| Driver | MySQL Connector/J |
| Git | Para clonar el repositorio |

## 3. Estructura del proyecto

```
Instituto/
├── evidencias/
│   ├── 01_login_error.jpg
│   ├── 02__lista_estudiantes_asignaturas.jpg
│   ├── 03_registro_nota.png
│   ├── 04_consultar_notas.png
│   ├── 05_estudiante_consulta_nota.png
│   ├── 06_nota_invalida.png
│   ├── 07_ID_estudiante_inexistente.png
│   ├── 08_nota_duplicada.png
│   ├── 09_entrada_no_numerica.png
│   ├── 10_cerrar_sesion.png
│   └── 11_persistencia_mysql.png
├── diagram/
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

> **Nota:** 
> los `estudiante_id` de las cuentas `ana` y `luis` deben coincidir con los ID reales de Ana y Luis en la tabla `estudiantes`. 
> Si no son 1 y 2, ajustar el `INSERT` de `usuarios`.

La carga también puede hacerse desde la terminal; ver [7.3 Preparar la base de datos](#73-preparar-la-base-de-datos).

## 5. Instalación del driver MySQL Connector/J

1. Descargar **Connector/J** (opción *Platform Independent*) desde <https://dev.mysql.com/downloads/connector/j/> y extraer el `.jar`.
2. Copiar el archivo a la carpeta `lib/` del proyecto (ej. `lib/mysql-connector-j-8.x.x.jar`). Si la carpeta no existe, crearla en la raíz del proyecto.
3. En IntelliJ IDEA: **File > Project Structure > Libraries > `+` > Java**, seleccionar el `.jar` y confirmar con **OK**.

> El `.jar` no se sube al repositorio (`lib/*.jar` está en `.gitignore`). Quien clone el proyecto debe descargar el driver y agregarlo como se indica arriba.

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

Para definirlas desde la terminal de cada sistema operativo, ver [7.6](#76-ejecutar-desde-la-terminal-windows-macos-y-linux).

> No escribir credenciales reales en el código, en este README ni en archivos versionados. La configuración local (`.idea/`, `.env`) está excluida por `.gitignore`.

## 7. Ejecución

Esta sección explica cómo obtener el proyecto desde el repositorio y ejecutarlo en **Windows, macOS y Linux**.

### 7.1 Clonar el repositorio

Funciona igual en los tres sistemas (en Windows, usar PowerShell, CMD o Git Bash):

```
git clone https://github.com/MelvaSuarez29/instituto-jdbc-login.git
cd instituto-jdbc-login
```

### 7.2 Preparar la base de datos

**Opción A: phpMyAdmin.** Seguir los pasos de [Cómo cargar el script](#cómo-cargar-el-script).

**Opción B: terminal de MySQL.** Desde la carpeta del proyecto, en cualquier sistema operativo:

```
mysql -u TU_USUARIO -p -e "CREATE DATABASE IF NOT EXISTS instituto CHARACTER SET utf8mb4;"
mysql -u TU_USUARIO -p instituto < sql/instituto.sql
```

```
cmd /c "mysql -u TU_USUARIO -p instituto < sql/instituto.sql"
```

Verificar que los datos se cargaron:

```
mysql -u TU_USUARIO -p -e "USE instituto; SELECT id, usuario, perfil, estudiante_id FROM usuarios;"
```

Ejecutar el script **una sola vez**: repetirlo puede generar errores de claves duplicadas.

### 7.3 Agregar el driver

Descargar el `.jar` de MySQL Connector/J (ver [sección 5](#5-instalación-del-driver-mysql-connectorj)) y dejarlo en la carpeta `lib/` del proyecto:

```
instituto-jdbc-login/
└── lib/
    └── mysql-connector-j-8.x.x.jar
```

### 7.4 Ejecutar con IntelliJ IDEA

Funciona igual en Windows, macOS y Linux.

1. **File > Open** y seleccionar la carpeta `instituto-jdbc-login`.
2. **File > Project Structure > Project** y elegir un **SDK 21** o superior.
3. **File > Project Structure > Modules**: marcar `src` como carpeta de **Sources**.
4. **File > Project Structure > Libraries > `+` > Java** y seleccionar el `.jar` de `lib/`.
5. Abrir `src/Main.java`, ejecutarlo una vez (`Run > Run 'Main'`) para que se cree la configuración y luego ir a **Run > Edit Configurations > Environment variables** para escribir `MYSQL_USER=tu_usuario;MYSQL_PASSWORD=tu_contraseña`.
6. Ejecutar de nuevo con `Run > Run 'Main'`. La interacción ocurre en la ventana **Run** de IntelliJ.

### 7.5 Ejecutar desde la terminal (Windows, macOS y Linux)

Los comandos se ejecutan desde la **raíz del proyecto** (donde están `src/` y `lib/`). Hay tres pasos: definir las variables de entorno, compilar y ejecutar.

### Linux y macOS (bash o zsh)

**1. Variables de entorno (solo para esta sesión de terminal)**
```
export MYSQL_USER=tu_usuario
export MYSQL_PASSWORD=tu_contraseña
```
**2. Compilar**
```
mkdir -p out
javac -cp "lib/*" -d out $(find src -name "*.java")
```
**3. Ejecutar**
```
java -cp "out:lib/*" Main
```

### Windows (PowerShell)

**1. Variables de entorno (solo para esta sesión de terminal)**
```
$env:MYSQL_USER = "tu_usuario"
$env:MYSQL_PASSWORD = "tu_contraseña"
```
**2. Compilar**
```
New-Item -ItemType Directory -Force out | Out-Null
javac -cp "lib/*" -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
```
**3. Ejecutar**
```
java -cp "out;lib/*" Main
```

#### Windows (CMD)

**1. Variables de entorno**
```
set MYSQL_USER=tu_usuario
set MYSQL_PASSWORD=tu_contraseña
```
**2. Compilar**
```
mkdir out
dir /s /b src\*.java > fuentes.txt
javac -cp "lib/*" -d out @fuentes.txt
```
**3. Ejecutar**
```
java -cp "out;lib/*" Main
```
**Diferencia entre sistemas:** el separador del classpath es `:` en Linux y macOS, y `;` en Windows. El archivo temporal `fuentes.txt` puede borrarse después de compilar.

> Si las variables de entorno no están definidas, aparecerá un error de conexión (ver [Solución de problemas](#12-solución-de-problemas)). Las carpetas `out/` y los `.jar` están excluidos por `.gitignore`.

### 7.6 Uso de la aplicación

Al iniciar, se muestra el menú principal:

```
--- INSTITUTO ---
1. Iniciar sesion | 2. Salir
```

1. Elegir `1`, escribir el usuario y la contraseña de alguna de las [cuentas de prueba](#8-cuentas-de-prueba).
2. El sistema recupera el perfil desde MySQL y abre el menú correspondiente (**estudiante** o **profesor**).
3. Como **profesor**: ver estudiantes (`1`) y asignaturas (`2`) para conocer los ID, registrar una nota (`3`) escribiendo ID de estudiante, ID de asignatura y la nota con punto decimal (ej. `9.5`), y ver todas las notas (`4`). Con `5` se cierra la sesión.
4. Como **estudiante**: ver sus notas (`1`) o cerrar sesión (`2`).
5. Tras cerrar sesión se vuelve al menú principal y se puede ingresar con otra cuenta. La opción `2` del menú principal termina el programa.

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

### Menús

```
ESTUDIANTE: ana
1. Mis notas | 2. Cerrar sesion
```

```
PROFESOR: profesor
1. Estudiantes | 2. Asignaturas
3. Registrar nota | 4. Ver notas | 5. Salir
```

## 10. Resultados de las pruebas

**Escenario base:** iniciar sesión como `profesor / profe123`, registrar **9.50** para Ana y **8.00** para Luis en *Programación Orientada a Objetos* (con los ID reales), consultar todas las notas, cerrar sesión e ingresar como `ana / ana123`.

Salida esperada para Ana (la nota de Luis **no** debe aparecer):

```
ESTUDIANTE: ana
1. Mis notas | 2. Cerrar sesion
1
Programacion Orientada a Objetos | 9.5
```

### Lista de verificación

| # | Prueba | Resultado esperado | Estado |
|---|---|---|:---:|
| 1 | Usuario o contraseña incorrectos | Mensaje `Credenciales incorrectas`; no se accede a ningún menú | [✔️ P1](evidencias/01_login_error.jpg) |
| 2 | Profesor lista estudiantes y asignaturas | El sistema muestra las tablas correctamente con sus IDs y datos | [✔️ P2](evidencias/02_lista_estudiantes_asignaturas.jpg) |
| 3 | Profesor inserta nota | Registra la nota exitosamente y confirma con `Notas registradas: 1` | [✔️ P3](evidencias/03_registro_nota.png) |
| 4 | Profesor consulta notas | Visualiza la lista completa de todas las notas del sistema | [✔️ P4](evidencias/04_consultar_notas.png) |
| 5 | Ana y Luis consultan sus notas | Cada uno ve únicamente sus propias notas, sin acceso a las del otro | [✔️ P5](evidencias/05_estudiante_consulta_nota.png) |
| 6 | Nota `-1`, `11` o `NaN` | Rechazada con el mensaje `Calificación incorrecta` | [✔️ P6](evidencias/06_nota_invalida.png) |
| 7 | ID de estudiante o asignatura inexistente | MySQL rechaza la inserción por clave foránea (Foreign Key) | [✔️ P7](evidencias/07_ID_estudiante_inexistente.png) |
| 8 | Nota duplicada (mismo estudiante y asignatura) | MySQL rechaza la segunda inserción por restricción `UNIQUE` | [✔️ P8](evidencias/08_nota_duplicada.png) |
| 9 | Entrada no numérica en el menú | Mensaje `Ingrese un número válido` y el menú continúa sin cerrarse | [✔️ P9](evidencias/09_entrada_no_numerica.png) |
| 10 | Cerrar sesión | Vuelve al menú inicial y permite ingresar con otro perfil | [✔️ P10](evidencias/10_cerrar_sesion.png) |
| 11 | Persistencia | Tras cerrar y volver a ejecutar Java, `SELECT * FROM notas;` conserva los datos | [✔️ P11](evidencias/11_persistencia_mysql.png) |


### Evidencia

Salida de consola **esperada** para cada prueba. Las capturas reales de la ejecución se encuentran adjuntas en cada caso y guardadas en la carpeta [`evidencias/`](evidencias/).

**1. Credenciales incorrectas**
```
--- INSTITUTO ---
1. Iniciar sesion | 2. Salir
   1
   Usuario: ana
   Contrasena: clave_erronea
   Credenciales incorrectas
```

**2. Profesor lista estudiantes y asignaturas**

```
PROFESOR: profesor
1. Estudiantes | 2. Asignaturas
   1
   --- LISTA DE ESTUDIANTES ---
   ID: 1 | Ana Lopez | Carrera: Software | Promedio: 9.2
   ID: 2 | Luis Perez | Carrera: Redes | Promedio: 8.5
   ...
```

**3. Profesor registra nota**
```
PROFESOR: profesor
1. Estudiantes | 2. Asignaturas
3. Registrar nota | 4. Ver notas | 5. Salir
   3
   ID estudiante: 1
   ID asignatura: 3
   Nota (usar punto decimal): 8.5
   Notas registradas: 1
```

**4. Profesor consulta todas las notas**
```
4
Ana Lopez | Programacion Orientada a Objetos | 9.5
Luis Perez | Programacion Orientada a Objetos | 8.0
Ana Lopez | Estructura de Datos | 8.5
```

**5. Estudiante consulta solo sus notas** (ejemplo con Ana)

```
ESTUDIANTE: ana
1. Mis notas | 2. Cerrar sesion
   1
   Programacion Orientada a Objetos | 9.5
   Estructura de Datos | 8.5
```

**6. Nota inválida** (`-1`, `11` o `NaN`)

```
Nota (usar punto decimal): 11
Calificacion incorrecta
```

**7. ID inexistente** (clave foránea)

```
ID estudiante: 99
ID asignatura: 1
Nota (usar punto decimal): 7
Error SQL: Cannot add or update a child row: a foreign key constraint fails ...
```

**8. Nota duplicada** (`UNIQUE`)
```
Error SQL: Duplicate entry '1-1' for key 'notas.estudiante_id'
```

**9. Entrada no numérica**
```
ID estudiante: abc
Error: Debes ingresar un número válido.
```

**10. Cierre de sesión**

```
--- INSTITUTO ---
1. Iniciar sesion | 2. Salir
```

**11. Persistencia en MySQL**
```sql
SELECT * FROM notas;
```


Las filas registradas siguen presentes después de cerrar y volver a ejecutar la aplicación.

## 11. Seguridad

- **Consultas parametrizadas:** todas las consultas con datos del usuario usan `PreparedStatement`, sin concatenar valores en el SQL (previene inyección SQL).
- **Contraseñas con hash:** se guardan con `SHA2(...,256)` y la comparación se hace en la base de datos. `Usuario` representa la sesión y **no contiene la contraseña**.
- **Credenciales fuera del código:** se leen desde variables de entorno.
- **Recursos JDBC:** `try-with-resources` cierra conexiones, sentencias y resultados aunque ocurra un error.
- **Validación en dos capas:** la nota se valida en Java (`0 ≤ nota ≤ 10`, lo que también rechaza `NaN`) y en MySQL con `CHECK`.

>`SHA2` es una **simplificación didáctica**. En un sistema real se debe usar **Argon2id, bcrypt o PBKDF2 con salt**. No utilizar datos ni contraseñas reales.

## 12. Solución de problemas
| Mensaje | Causa probable | Qué revisar |
|---|---|---|
| `No suitable driver` | Falta el driver | Agregar Connector/J en *File > Project Structure > Libraries* o incluir `lib/*` en el classpath |
| `Access denied for user` | Credenciales incorrectas | Revisar `MYSQL_USER` y `MYSQL_PASSWORD` en la configuración de ejecución o en la terminal |
| `Communications link failure` | Servidor apagado o puerto distinto | Iniciar MySQL (en MySQL Workbench o XAMPP) y comprobar el puerto 3306 |
| `Unknown database 'instituto'` | Base de datos no creada | Crear la base y ejecutar `sql/instituto.sql` en **MySQL Workbench** o en **XAMPP (phpMyAdmin)** |
| `Table 'instituto.usuarios' doesn't exist` | Script SQL no ejecutado | Ejecutar `sql/instituto.sql` en **MySQL Workbench** o en **XAMPP (phpMyAdmin)** |
| Siempre aparece `Credenciales incorrectas` | Cuentas no cargadas o contraseña mal escrita | Verificar `SELECT * FROM usuarios;` y los datos de [cuentas de prueba](#8-cuentas-de-prueba) |
| Las restricciones `CHECK` no se aplican | MySQL anterior a 8.0.16 | Actualizar a MySQL 8.0.16 o posterior (tanto en Workbench como en XAMPP) |
---
> ***Autor:** Melva Suarez*  
> ***Link repositorio:** [Instituto](https://github.com/MelvaSuarez29/instituto-jdbc-login.git)*   
> El siguiente proyecto se realizó con fines académicos e implementa autenticación por usuario y contraseña, autorización por perfil (estudiante y profesor) y registro de calificaciones en consola con Java, JDBC y MySQL. No incluye datos ni credenciales reales. El promedio
> anterior de los estudiantes no se actualiza en este taller.