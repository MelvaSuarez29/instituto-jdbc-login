<div align="center">
  <h1 style="border-bottom: none; margin-bottom: 0;">Escuela Politécnica Nacional - EPN</h1>
  <h2 style="border-bottom: none; margin-top: 0; margin-bottom: 0;">Escuela de Formación de Tecnólogos - ESFOT</h2>
  <h3 style="margin-top: 10px;">Sistema académico con login</h3>
  <h3 style="margin-top: 10px;">Interfaz gráfica JavaFX</h3>
</div>

> **Estudiante:** Melva Patricia Suarez C.  
> **Asignatura:** Programación Orientada a Objetos  
> **Lenguaje:** Java (JDK 21 o superior · probado en JDK 21)  
> **Tecnologías:** Java · JDBC · MySQL 8 · IntelliJ IDEA

> Esta versión migra el sistema de consola a una aplicación de escritorio con **JavaFX 21, FXML y Scene Builder**.
> Ya no utiliza `Scanner` ni menús de consola: toda la interacción se hace con ventanas, tablas, formularios y alertas.

## Tabla de contenido

1. [Descripción y alcance](#1-descripción-y-alcance)
2. [Requisitos](#2-requisitos)
3. [Estructura del proyecto](#3-estructura-del-proyecto)
4. [Base de datos](#4-base-de-datos)
5. [Instalación del driver MySQL Connector/J](#5-instalación-del-driver-mysql-connectorj)
6. [Variables de entorno](#6-variables-de-entorno)
7. [Ejecución](#7-ejecución)
    - [7.1 Clonar el repositorio](#71-clonar-el-repositorio)
    - [7.2 Preparar la base de datos](#72-preparar-la-base-de-datos)
    - [7.3 Agregar el driver](#73-agregar-el-driver)
    - [7.4 Ejecutar con IntelliJ IDEA](#74-ejecutar-con-intellij-idea)
    - [7.5 Ejecutar desde la terminal](#75-ejecutar-desde-la-terminal-windows-macos-y-linux)
    - [7.6 Uso de la aplicación](#76-uso-de-la-aplicación)
8. [Cuentas de prueba](#8-cuentas-de-prueba)
9. [Permisos por perfil](#9-permisos-por-perfil)
10. [Resultados de las pruebas](#10-resultados-de-las-pruebas)
11. [Seguridad](#11-seguridad)
12. [Solución de problemas](#12-solución-de-problemas)

## 1. Descripción y alcance

Este proyecto evoluciona el sistema **Instituto** de consola (taller anterior) a una **aplicación de escritorio con interfaz gráfica**. Se reutilizan los modelos, los DAO, las consultas SQL y la conexión existentes; los DAO ahora **devuelven objetos y colecciones** en lugar de imprimir resultados. La aplicación incluye:

- **Autenticación (RF01):** ventana de inicio de sesión con `TextField`, `PasswordField`, botones **Ingresar** y **Limpiar** y mensajes de validación. Las credenciales se verifican contra MySQL; las credenciales incorrectas no cierran la aplicación.
- **Navegación según perfil (RF02):** el perfil se obtiene de la base de datos, nunca de una elección del usuario.
    - **ESTUDIANTE:** consulta únicamente sus notas y cierra sesión.
    - **PROFESOR:** consulta estudiantes y asignaturas, registra notas, consulta todas las notas y cierra sesión.
- **Consultas con `TableView` (RF04, RF06, RF07, RF10):** notas del estudiante, estudiantes, asignaturas y consulta general de notas con `JOIN` (nombres en lugar de identificadores).
- **Registro de calificaciones (RF08, RF09):** formulario con dos `ComboBox` cargados dinámicamente desde MySQL, campo de calificación, botones **Registrar** y **Limpiar** y mensajes con `Label`/`Alert`. Valida estudiante y asignatura seleccionados, nota numérica y finita entre 0 y 10, nota duplicada y perfil PROFESOR.
- **Cierre de sesión (RF11):** elimina la sesión, regresa al login con los campos limpios y no permite volver a pantallas anteriores sin autenticarse.

**Flujo de la arquitectura:** `Usuario → FXML → Controladores JavaFX → DAO → Conexión JDBC → MySQL`.

Se conservan las clases `Estudiante`, `Asignatura`, `Usuario`, `Nota` y sus DAO. Los métodos `consultarEstudiantes()` y `consultarAsignaturas()` siguen disponibles (ahora devuelven `ArrayList`). Existe una única clase de conexión (`conectorMysql`). No se incluye modificar ni eliminar notas, administrar usuarios, registrar estudiantes ni actualizar promedios.

## 2. Requisitos

| Componente | Versión / detalle |
|---|---|
| JDK | 21 o superior |
| JavaFX | 21 (se descarga con Maven) |
| Maven | 3.9 o superior (incluido en IntelliJ IDEA) |
| IDE | IntelliJ IDEA (opcional si se ejecuta desde la terminal con Maven) |
| Scene Builder | Para editar los archivos `.fxml` (opcional para ejecutar) |
| MySQL | **8.0.16 o posterior** (necesario para que se apliquen las restricciones `CHECK`) |
| Gestor de Base de Datos | **MySQL Workbench** o **phpMyAdmin (XAMPP)** para ejecutar el script SQL y verificar los datos (opcional; también se puede usar la terminal de MySQL) |
| Driver | MySQL Connector/J (dependencia Maven) |
| Git | Para clonar el repositorio |

## 3. Estructura del proyecto

```
Instituto/
├── capturas/                                  <- evidencias de las 20 pruebas JavaFX
│   ├── 01_login_estudiante.png
│   ├── 02_login_profesor.png
│   ├── 03_credenciales_incorrectas.png
│   ├── 04_campos_vacios.png
│   ├── 05_notas_propias.png
│   ├── 06_consulta_estudiantes.png
│   ├── 07_consulta_asignaturas.png
│   ├── 08_registro_valido.png
│   ├── 09_nota_negativa.png
│   ├── 10_nota_mayor_10.png
│   ├── 11_nota_texto.png
│   ├── 12_nota_duplicada.png
│   ├── 13_sin_estudiante.png
│   ├── 14_sin_asignatura.png
│   ├── 15_consulta_general.png
│   ├── 16_acceso_denegado.png
│   ├── 17_cerrar_sesion.png
│   ├── 18_otro_usuario.png
│   ├── 19_persistencia.png
│   └── 20_mysql_no_disponible.png
├── diagram/
│   ├── Diagrama_instituto.png                 <- diagrama de la versión de consola
│   └── Diagrama_instituto-JavaFx.drawio.png   <- diagrama UML JavaFX
├── evidencias/                                <- capturas del taller anterior (consola)
├── sql/
│   └── instituto.sql
├── src/
│   └── main/
│       ├── java/
│       │   ├── ec/edu/esfot/instituto/
│       │   │   ├── conexiones/
│       │   │   │   └── conectorMysql.java
│       │   │   ├── controladores/
│       │   │   │   ├── AsignaturasController.java
│       │   │   │   ├── EstudiantesController.java
│       │   │   │   ├── LoginController.java
│       │   │   │   ├── MenuEstudianteController.java
│       │   │   │   ├── MenuProfesorController.java
│       │   │   │   ├── NotasController.java
│       │   │   │   └── RegistrarNotaController.java
│       │   │   ├── dao/
│       │   │   │   ├── AsignaturaDAO.java
│       │   │   │   ├── EstudianteDAO.java
│       │   │   │   ├── NotaDAO.java
│       │   │   │   └── UsuarioDAO.java
│       │   │   ├── modelos/
│       │   │   │   ├── Asignatura.java
│       │   │   │   ├── Estudiante.java
│       │   │   │   ├── Nota.java
│       │   │   │   └── Usuario.java
│       │   │   ├── HelloApplication.java
│       │   │   └── Launcher.java
│       │   └── module-info.java
│       └── resources/ec/edu/esfot/instituto/
│           ├── asignaturas-view.fxml
│           ├── estudiante-menu-view.fxml
│           ├── estudiantes-view.fxml
│           ├── login-view.fxml
│           ├── notas-view.fxml
│           ├── profesor-menu-view.fxml
│           └── registrar-nota-view.fxml
├── .gitignore
├── pom.xml
└── README.md

```

## 3.1 Diagrama de clases
## 📐 Arquitectura y Diagrama UML

> El diseño sigue un patrón por capas para separar las responsabilidades:  
> Diagrama [Instituto JavaFX](diagram/Diagrama_instituto-JavaFx.drawio.png)  

 **Arquitectura por capas:**   
> **Usuario → FXML → Controladores JavaFX → DAO → `conectorMysql` (JDBC) → MySQL**.   

- Los controladores y los DAO utilizan los modelos.

```mermaid
classDiagram
    direction TB

    namespace arranque {
        class Launcher {
            +main(String[] args)$ void
        }
        class HelloApplication {
            <<Application>>
            -Stage stage$
            +start(Stage stage) void
            +cambiarVista(String fxml, String titulo)$ T
        }
    }

    namespace vistas_fxml {
        class LoginView["login-view.fxml"] {
            <<FXML>>
        }
        class MenuEstudianteView["estudiante-menu-view.fxml"] {
            <<FXML>>
        }
        class MenuProfesorView["profesor-menu-view.fxml"] {
            <<FXML>>
        }
        class EstudiantesView["estudiantes-view.fxml"] {
            <<FXML>>
        }
        class AsignaturasView["asignaturas-view.fxml"] {
            <<FXML>>
        }
        class RegistrarNotaView["registrar-nota-view.fxml"] {
            <<FXML>>
        }
        class NotasView["notas-view.fxml"] {
            <<FXML>>
        }
    }

    namespace controladores {
        class LoginController {
            <<Controller>>
            -TextField txtUsuario
            -PasswordField txtContrasena
            -Label lblMensaje
            -UsuarioDAO usuarioDAO
            +ingresar() void
            +limpiar() void
            -abrirMenuSegunPerfil(Usuario u) void
        }
        class MenuEstudianteController {
            <<Controller>>
            -Label lblBienvenida
            -Label lblUsuario
            -Label lblPerfil
            -Usuario usuario
            +setUsuario(Usuario u) void
            +consultarNotas() void
            +cerrarSesion() void
        }
        class MenuProfesorController {
            <<Controller>>
            -Label lblBienvenida
            -Label lblUsuario
            -Label lblPerfil
            -Usuario usuario
            +setUsuario(Usuario u) void
            +abrirEstudiantes() void
            +abrirAsignaturas() void
            +abrirRegistrarNota() void
            +abrirNotas() void
            +cerrarSesion() void
        }
        class EstudiantesController {
            <<Controller>>
            -TableView~Estudiante~ tabla
            -TableColumn colId, colNombre, colApellido
            -TableColumn colCarrera, colEdad, colPromedio
            -EstudianteDAO dao
            -Usuario usuario
            +initialize() void
            +setUsuario(Usuario u) void
            +volver() void
        }
        class AsignaturasController {
            <<Controller>>
            -TableView~Asignatura~ tabla
            -TableColumn colId, colNombre, colCreditos
            -AsignaturaDAO dao
            -Usuario usuario
            +initialize() void
            +setUsuario(Usuario u) void
            +volver() void
        }
        class RegistrarNotaController {
            <<Controller>>
            -ComboBox~Estudiante~ cbEstudiante
            -ComboBox~Asignatura~ cbAsignatura
            -TextField txtCalificacion
            -Label lblMensaje
            -EstudianteDAO estudianteDAO
            -AsignaturaDAO asignaturaDAO
            -NotaDAO notaDAO
            -Usuario usuario
            +setUsuario(Usuario u) void
            -cargarCombos() void
            +registrar() void
            -leerCalificacion() double
            +limpiar() void
            +volver() void
        }
        class NotasController {
            <<Controller>>
            -TableView~Nota~ tabla
            -TableColumn colEstudiante, colAsignatura, colCalificacion
            -NotaDAO dao
            -Usuario usuario
            +initialize() void
            +setUsuario(Usuario u) void
            +volver() void
        }
    }

    namespace dao {
        class UsuarioDAO {
            -conectorMysql mysql
            +login(String usuario, String contrasena) Usuario
        }
        class EstudianteDAO {
            -conectorMysql mysql
            +consultarEstudiantes() ArrayList~Estudiante~
        }
        class AsignaturaDAO {
            -conectorMysql mysql
            +consultarAsignaturas() ArrayList~Asignatura~
        }
        class NotaDAO {
            -conectorMysql mysql
            +insertarNota(Nota n, Usuario u) int
            +existeNota(int estId, int asigId) boolean
            +consultarMisNotas(Usuario u) ArrayList~Nota~
            +consultarTodasNotas(Usuario u) ArrayList~Nota~
            -exigirPerfil(Usuario u, String perfil) void
        }
    }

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
            -String usuario
            -String perfil
            -Integer estudianteId
            +Usuario(int, String, String, Integer)
            +getId() int
            +getUsuario() String
            +getPerfil() String
            +getEstudianteId() Integer
            +esProfesor() boolean
            +esEstudiante() boolean
        }
        class Estudiante {
            -int id
            -String nombre
            -String apellido
            -String carrera
            -int edad
            -double promedio
            +getters()
            +toString() String
        }
        class Asignatura {
            -int id
            -String nombre
            -int creditos
            +getters()
            +toString() String
        }
        class Nota {
            -int id
            -int estudianteId
            -int asignaturaId
            -int profesorId
            -double calificacion
            -String estudianteNombre
            -String asignaturaNombre
            +Nota(estudianteId, asignaturaId, calificacion)
            +Nota(7 campos con nombres JOIN)
            +getters()
        }
    }

    class MySQL["MySQL · instituto"] {
        <<database>>
        estudiantes
        asignaturas
        usuarios
        notas
    }

    %% Arranque y vistas
    Launcher ..> HelloApplication : launch()
    HelloApplication ..> LoginView : carga

    LoginView --> LoginController : fx controller
    MenuEstudianteView --> MenuEstudianteController : fx controller
    MenuProfesorView --> MenuProfesorController : fx controller
    EstudiantesView --> EstudiantesController : fx controller
    AsignaturasView --> AsignaturasController : fx controller
    RegistrarNotaView --> RegistrarNotaController : fx controller
    NotasView --> NotasController : fx controller

    %% Controladores -> DAO
    LoginController ..> UsuarioDAO : autentica
    EstudiantesController ..> EstudianteDAO : consulta
    AsignaturasController ..> AsignaturaDAO : consulta
    RegistrarNotaController ..> EstudianteDAO : llena ComboBox
    RegistrarNotaController ..> AsignaturaDAO : llena ComboBox
    RegistrarNotaController ..> NotaDAO : registra
    NotasController ..> NotaDAO : consulta

    %% Navegación y sesión: cada pantalla recibe el Usuario autenticado
    LoginController ..> HelloApplication : cambiarVista()
    MenuEstudianteController ..> HelloApplication : cambiarVista()
    MenuProfesorController ..> HelloApplication : cambiarVista()
    EstudiantesController ..> HelloApplication : cambiarVista()
    AsignaturasController ..> HelloApplication : cambiarVista()
    RegistrarNotaController ..> HelloApplication : cambiarVista()
    NotasController ..> HelloApplication : cambiarVista()
    LoginController ..> Usuario : lo obtiene del login
    MenuEstudianteController ..> Usuario : setUsuario
    MenuProfesorController ..> Usuario : setUsuario
    EstudiantesController ..> Usuario : setUsuario
    AsignaturasController ..> Usuario : setUsuario
    RegistrarNotaController ..> Usuario : profesor responsable
    NotasController ..> Usuario : setUsuario

    %% DAO -> conexión -> base de datos
    UsuarioDAO ..> conectorMysql : usa
    EstudianteDAO ..> conectorMysql : usa
    AsignaturaDAO ..> conectorMysql : usa
    NotaDAO ..> conectorMysql : usa
    conectorMysql --> MySQL : JDBC

    %% DAO -> modelos
    UsuarioDAO ..> Usuario : crea
    EstudianteDAO ..> Estudiante : crea
    AsignaturaDAO ..> Asignatura : crea
    NotaDAO ..> Nota : crea
    NotaDAO ..> Usuario : valida perfil

    %% Relaciones entre modelos (claves foráneas)
    Usuario "0..1" --> "1" Estudiante : estudiante_id
    Nota "*" --> "1" Estudiante : estudiante_id
    Nota "*" --> "1" Asignatura : asignatura_id
    Nota "*" --> "1" Usuario : profesor_id
```

| Paquete | Responsabilidad |
|---|---|
| `arranque` (raíz) | `Launcher` inicia JavaFX; `HelloApplication` conserva el `Stage`, carga `login-view.fxml` y ofrece `cambiarVista(...)` para navegar entre pantallas. |
| `vistas_fxml` (resources) | Siete interfaces editables en Scene Builder, cada una con su `fx:controller`. |
| `controladores` | Eventos de la interfaz; reciben el `Usuario` autenticado con `setUsuario(Usuario)`, validan entradas y perfil y llaman a los DAO. No contienen SQL. |
| `dao` | Acceso a datos con `PreparedStatement` y `try-with-resources`; devuelven objetos o `ArrayList` en lugar de imprimir. |
| `conexiones` | Conexión a MySQL mediante JDBC, con credenciales tomadas de variables de entorno. |
| `modelos` | Clases del dominio: `Estudiante`, `Asignatura`, `Usuario` (sesión, sin contraseña) y `Nota`. |

## 4. Base de datos

Base de datos: **`instituto`**. El script completo está en [`sql/instituto.sql`](sql/instituto.sql) e incluye las **cuatro tablas en orden de dependencia** y datos ficticios:

1. `estudiantes`
2. `asignaturas`
3. `usuarios` (depende de `estudiantes`)
4. `notas` (depende de `estudiantes`, `asignaturas` y `usuarios`)

| Tabla | Propósito | Mínimo exigido | Registros del script |
|---|---|:---:|:---:|
| `estudiantes` | Información de estudiantes | 8 | 10 |
| `asignaturas` | Asignaturas disponibles | 6 | 10 |
| `usuarios` | Credenciales y perfiles (8 estudiantes y 2 profesores) | 10 | 10 |
| `notas` | Calificaciones registradas | 15 | 15 |

### Relaciones

- `estudiantes` 1 : N `notas`
- `asignaturas` 1 : N `notas`
- `usuarios` (profesor) 1 : N `notas`
- `estudiantes` 1 : 0..1 `usuarios`

Se conserva **una nota por estudiante y asignatura**, entre 0 y 10. El profesor que registra la nota se obtiene de la sesión autenticada.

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

1. Abrir **phpMyAdmin** (o MySQL Workbench) y seleccionar (o crear) la base `instituto`.
2. Abrir la pestaña **SQL**, pegar el contenido de `sql/instituto.sql` y ejecutar **una sola vez**.
3. Verificar con:

```sql
SELECT * FROM estudiantes;
SELECT * FROM asignaturas;
SELECT id, usuario, perfil, estudiante_id FROM usuarios;
SELECT * FROM notas;
```

> **Nota:**
> el script crea las cuentas de estudiante con el `estudiante_id` de cada estudiante (1 a 8) y las de profesor con `estudiante_id` nulo.
> Si se cambian los datos de `estudiantes`, ajustar el `INSERT` de `usuarios`.
> El script elimina y vuelve a crear la base `instituto` (`DROP DATABASE IF EXISTS`); no ejecutarlo sobre datos que se quieran conservar.

La carga también puede hacerse desde la terminal; ver [7.2 Preparar la base de datos](#72-preparar-la-base-de-datos).

## 5. Instalación del driver MySQL Connector/J

En esta versión el driver **no se copia manualmente**: Maven lo descarga como dependencia al abrir el proyecto o al compilar. Dependencias principales del `pom.xml` (el conector usado es la versión **26.10.0**):

```xml
<dependencies>
    <!-- JavaFX -->
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-controls</artifactId>
        <version>21.0.5</version>
    </dependency>
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-fxml</artifactId>
        <version>21.0.5</version>
    </dependency>
    <!-- MySQL Connector/J (JDBC) -->
    <dependency>
        <groupId>com.mysql</groupId>
        <artifactId>mysql-connector-j</artifactId>
        <version>26.10.0</version>
    </dependency>
</dependencies>
```

1. Abrir el proyecto en IntelliJ IDEA como proyecto **Maven** (`File > Open` y seleccionar `pom.xml`).
2. Esperar a que IntelliJ importe las dependencias (o ejecutar `mvn dependency:resolve`).
3. Si el IDE no las reconoce: panel **Maven > Reload All Maven Projects**.

> Los `.jar` y la carpeta `target/` no se suben al repositorio (están en `.gitignore`).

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

**Configuración en IntelliJ IDEA:** `Run > Edit Configurations > (seleccionar la configuración de HelloApplication o Launcher) > Environment variables` y escribir:

```
MYSQL_USER=tu_usuario;MYSQL_PASSWORD=tu_contraseña
```

Para definirlas desde la terminal de cada sistema operativo, ver [7.5](#75-ejecutar-desde-la-terminal-windows-macos-y-linux).

> No escribir credenciales reales en el código, en este README ni en archivos versionados. La configuración local (`.idea/`, `.env`) está excluida por `.gitignore`.

## 7. Ejecución

Esta sección explica cómo obtener el proyecto desde el repositorio y ejecutarlo en **Windows, macOS y Linux**.

### 7.1 Clonar el repositorio

La versión con interfaz gráfica JavaFX está en la rama **`javafx-migration`**. La rama `master` conserva la versión de consola del taller anterior.

**Opción A: clonar directamente la rama** (funciona igual en Windows, macOS y Linux; en Windows usar PowerShell, CMD o Git Bash):

```
git clone -b javafx-migration https://github.com/MelvaSuarez29/instituto-jdbc-login.git
cd instituto-jdbc-login
```

**Opción B: clonar solo esa rama** (sin traer el historial de `master`):

```
git clone -b javafx-migration --single-branch https://github.com/MelvaSuarez29/instituto-jdbc-login.git
cd instituto-jdbc-login
```

**Opción C: descargar el ZIP sin Git.** Al extraerlo, la carpeta se llama `instituto-jdbc-login-javafx-migration` (no incluye el historial de commits):

- Ver la rama en GitHub: <https://github.com/MelvaSuarez29/instituto-jdbc-login/tree/javafx-migration>
- Descargar el ZIP de la rama: <https://github.com/MelvaSuarez29/instituto-jdbc-login/archive/refs/heads/javafx-migration.zip>

Si el repositorio ya estaba clonado, cambiar a la rama con:

```
git fetch origin
git checkout javafx-migration
```

Verificar que se está en la rama correcta (debe mostrar `javafx-migration`):

```
git branch --show-current
```

### 7.2 Preparar la base de datos

**Opción A: phpMyAdmin / MySQL Workbench.** Seguir los pasos de [Cómo cargar el script](#cómo-cargar-el-script).

**Opción B: terminal de MySQL.** Desde la carpeta del proyecto, en cualquier sistema operativo:

```
mysql -u TU_USUARIO -p < sql/instituto.sql
```

En Windows con CMD, si la redirección `<` falla:

```
cmd /c "mysql -u TU_USUARIO -p < sql/instituto.sql"
```

Verificar que los datos se cargaron:

```
mysql -u TU_USUARIO -p -e "USE instituto; SELECT id, usuario, perfil, estudiante_id FROM usuarios;"
```

Ejecutar el script **una sola vez**: el propio script recrea la base, pero repetirlo borra las notas registradas desde la aplicación.

### 7.3 Agregar el driver

No hay que descargar ni copiar ningún `.jar`: la dependencia `mysql-connector-j` ya está declarada en el `pom.xml` (ver [sección 5](#5-instalación-del-driver-mysql-connectorj)). Basta con que Maven pueda descargar las dependencias la primera vez (se requiere conexión a Internet).

### 7.4 Ejecutar con IntelliJ IDEA

Funciona igual en Windows, macOS y Linux.

1. **File > Open** y seleccionar el archivo `pom.xml` de la carpeta `instituto-jdbc-login` (abrir como proyecto).
2. **File > Project Structure > Project** y elegir un **SDK 21** o superior.
3. Esperar la importación de Maven (ver [sección 5](#5-instalación-del-driver-mysql-connectorj)).
4. Abrir `src/main/java/ec/edu/esfot/instituto/Launcher.java` y ejecutarlo una vez (`Run > Run 'Launcher'`) para que se cree la configuración.
5. Ir a **Run > Edit Configurations > Environment variables** y escribir `MYSQL_USER=tu_usuario;MYSQL_PASSWORD=tu_contraseña`.
6. Ejecutar de nuevo con `Run > Run 'Launcher'`. Se abre la ventana de **inicio de sesión**.

Para editar las pantallas: clic derecho sobre un archivo `.fxml` y **Open in SceneBuilder**.

### 7.5 Ejecutar desde la terminal (Windows, macOS y Linux)

Los comandos se ejecutan desde la **raíz del proyecto** (donde está `pom.xml`). Hay tres pasos: definir las variables de entorno, compilar y ejecutar con el plugin de JavaFX para Maven.

### Linux y macOS (bash o zsh)

**1. Variables de entorno (solo para esta sesión de terminal)**
```
export MYSQL_USER=tu_usuario
export MYSQL_PASSWORD=tu_contraseña
```
**2. Compilar**
```
mvn clean compile
```
**3. Ejecutar**
```
mvn javafx:run
```

### Windows (PowerShell)

**1. Variables de entorno (solo para esta sesión de terminal)**
```
$env:MYSQL_USER = "tu_usuario"
$env:MYSQL_PASSWORD = "tu_contraseña"
```
**2. Compilar**
```
mvn clean compile
```
**3. Ejecutar**
```
mvn javafx:run
```

#### Windows (CMD)

**1. Variables de entorno**
```
set MYSQL_USER=tu_usuario
set MYSQL_PASSWORD=tu_contraseña
```
**2. Compilar**
```
mvn clean compile
```
**3. Ejecutar**
```
mvn javafx:run
```
**Diferencia entre sistemas:** solo cambia la forma de definir las variables de entorno; los comandos de Maven son los mismos. Si Maven no está instalado, usar el panel **Maven** de IntelliJ (`Plugins > javafx > javafx:run`).

> Si las variables de entorno no están definidas, la aplicación mostrará una alerta de error de conexión (ver [Solución de problemas](#12-solución-de-problemas)). La carpeta `target/` está excluida por `.gitignore`.

### 7.6 Uso de la aplicación

Al iniciar, se muestra la ventana de **inicio de sesión** con el nombre del instituto, los campos **Usuario** y **Contraseña** y los botones **Ingresar** y **Limpiar**.

1. Escribir el usuario y la contraseña de alguna de las [cuentas de prueba](#8-cuentas-de-prueba) y pulsar **Ingresar**. Si los campos están vacíos o las credenciales son incorrectas, se muestra un mensaje y la aplicación continúa abierta.
2. El sistema recupera el perfil desde MySQL y abre el menú correspondiente (**estudiante** o **profesor**).
3. Como **profesor**: en el menú elegir **Estudiantes** y **Asignaturas** para consultar las tablas, **Registrar calificación** para guardar una nota (seleccionar estudiante y asignatura en los `ComboBox`, escribir la nota con punto decimal, ej. `9.5`, y pulsar **Registrar**), **Consultar calificaciones** para ver todas las notas y **Cerrar sesión**.
4. Como **estudiante**: pulsar **Consultar calificaciones** para ver sus asignaturas y notas, o **Cerrar sesión**.
5. Al cerrar sesión se vuelve a la ventana de login con los campos limpios y se puede ingresar con otra cuenta. Las pantallas anteriores no son accesibles sin autenticarse de nuevo.

## 8. Cuentas de prueba

Todas son **ficticias** y solo sirven para pruebas locales.

| Usuario | Contraseña | Perfil | Estudiante asociado |
|---|---|---|---|
| `profesor` | `profe123` | PROFESOR | — |
| `profesor2` | `profe456` | PROFESOR | — |
| `ana` | `ana123` | ESTUDIANTE | Ana Lopez |
| `luis` | `luis123` | ESTUDIANTE | Luis Perez |
| `carlos` | `carlos123` | ESTUDIANTE | Carlos Mendoza |
| `maria` | `maria123` | ESTUDIANTE | Maria Gonzalez |
| `pedro` | `pedro123` | ESTUDIANTE | Pedro Ramirez |
| `david` | `david123` | ESTUDIANTE | David Mendez |
| `diego` | `diego123` | ESTUDIANTE | Diego Castillo |
| `valeria` | `valeria123` | ESTUDIANTE | Valeria Morales |

```sql
INSERT INTO usuarios (usuario, contrasena, perfil, estudiante_id) VALUES
('profesor',  SHA2('profe123',256),   'PROFESOR',   NULL),
('profesor2', SHA2('profe456',256),   'PROFESOR',   NULL),
('ana',       SHA2('ana123',256),     'ESTUDIANTE', 1),
('luis',      SHA2('luis123',256),    'ESTUDIANTE', 2),
('carlos',    SHA2('carlos123',256),  'ESTUDIANTE', 3),
('maria',     SHA2('maria123',256),   'ESTUDIANTE', 4),
('pedro',     SHA2('pedro123',256),   'ESTUDIANTE', 5),
('david',     SHA2('david123',256),   'ESTUDIANTE', 6),
('diego',     SHA2('diego123',256),   'ESTUDIANTE', 7),
('valeria',   SHA2('valeria123',256), 'ESTUDIANTE', 8);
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

- El perfil se obtiene de la **base de datos**; el usuario no puede elegirlo.
- El filtro de `consultarMisNotas` usa el **ID de la sesión** (`usuario.getEstudianteId()`); nunca un identificador ingresado o seleccionado por el usuario.
- El profesor que registra la nota se obtiene de la **sesión** (`usuario.getId()`); no se selecciona en la interfaz.
- Los permisos se verifican **en la interfaz y en los métodos**: ocultar botones no es suficiente. Cada controlador recibe el usuario autenticado con `setUsuario(Usuario)` y comprueba que exista y que su perfil sea el permitido antes de cargar datos, y cada método del DAO valida el perfil y rechaza la operación (acceso denegado) si no corresponde.
- El usuario autenticado pasa de una pantalla a otra con `setUsuario(Usuario)`; no hay una clase de sesión aparte. `cerrarSesion()` descarta la referencia y regresa a `login-view.fxml`, y la navegación se hace con `HelloApplication.cambiarVista(...)`.
- `NotasController` se reutiliza para ambos perfiles: el estudiante ve solo **Asignatura** y **Calificación** propias; el profesor ve **Estudiante**, **Asignatura** y **Calificación** de todas las notas.

### Menús

```
ESTUDIANTE (estudiante-menu-view.fxml)
[ Consultar calificaciones ]   [ Cerrar sesión ]
```

```
PROFESOR (profesor-menu-view.fxml)
[ Estudiantes ]  [ Asignaturas ]  [ Registrar calificación ]
[ Consultar calificaciones ]      [ Cerrar sesión ]
```

## 10. Resultados de las pruebas

**Escenario base:** iniciar sesión como `profesor / profe123`, registrar una nota nueva desde el formulario (por ejemplo Diego Castillo en *Física Mecánica*), consultar todas las notas, cerrar sesión e ingresar como `ana / ana123`.

Resultado esperado para Ana (las notas de los demás estudiantes **no** deben aparecer):

| Asignatura | Calificación |
|---|:---:|
| Programación Orientada a Objetos | 9.50 |
| Base de Datos | 8.75 |

### Lista de verificación

> Las capturas se guardan en [`capturas/`](capturas).

| # | Prueba | Resultado esperado | Estado |
|---|---|---|:---:|
| 1 | Login estudiante válido | Se abre el menú del estudiante | [✔️ P1](capturas/01_login_estudiante.png) |
| 2 | Login profesor válido | Se abre el menú del profesor | [✔️ P2](capturas/02_login_profesor.png) |
| 3 | Credenciales incorrectas | Acceso rechazado con mensaje; la aplicación sigue abierta | [✔️ P3](capturas/03_credenciales_incorrectas.png) |
| 4 | Campos de login vacíos | Mensaje de validación | [✔️ P4](capturas/04_campos_vacios.png) |
| 5 | Consultar notas propias | El estudiante ve solo sus notas | [✔️ P5](capturas/05_notas_propias.png) |
| 6 | Consultar estudiantes | `TableView` con datos de MySQL | [✔️ P6](capturas/06_consulta_estudiantes.png) |
| 7 | Consultar asignaturas | `TableView` con datos de MySQL | [✔️ P7](capturas/07_consulta_asignaturas.png) |
| 8 | Registrar nota válida | Registro persistente y mensaje de éxito | [✔️ P8](capturas/08_registro_valido.png) |
| 9 | Nota negativa | Rechazada con mensaje de error | [✔️ P9](capturas/09_nota_negativa.png) |
| 10 | Nota superior a 10 | Rechazada con mensaje de error | [✔️ P10](capturas/10_nota_mayor_10.png) |
| 11 | Texto como nota | Mensaje de validación numérica | [✔️ P11](capturas/11_nota_texto.png) |
| 12 | Nota duplicada | Rechazada (mismo estudiante y asignatura) | [✔️ P12](capturas/12_nota_duplicada.png) |
| 13 | Sin estudiante seleccionado | Mensaje de validación | [✔️ P13](capturas/13_sin_estudiante.png) |
| 14 | Sin asignatura seleccionada | Mensaje de validación | [✔️ P14](capturas/14_sin_asignatura.png) |
| 15 | Consultar todas las notas | Listado general con nombres (JOIN) | [✔️ P15](capturas/15_consulta_general.png) |
| 16 | Estudiante intenta operación de profesor | Acceso denegado | [✔️ P16](capturas/16_acceso_denegado.png) |
| 17 | Cerrar sesión | Regreso al login con campos limpios | [✔️ P17](capturas/17_cerrar_sesion.png) |
| 18 | Ingresar con otro usuario | Cambio de perfil y de menú | [✔️ P18](capturas/18_otro_usuario.png) |
| 19 | Reiniciar aplicación | Los datos registrados persisten | [✔️ P19](capturas/19_persistencia.png) |
| 20 | MySQL no disponible | Error controlado con alerta, sin cierre inesperado | [✔️ P20](capturas/20_mysql_no_disponible.png) |

## Evidencia

Comportamiento **esperado** en pantalla para cada prueba. 
Las capturas reales de la ejecución se guardan en la carpeta [`capturas/`](capturas/) 
(las del taller de consola permanecen en [`evidencias/`](evidencias/)).

| # | Acción en la interfaz | Mensaje o resultado en pantalla |
|---|---|---|
| 1 | Usuario `ana` / contraseña `ana123` | Menú del estudiante con bienvenida, nombre y perfil |
| 2 | Usuario `profesor` / contraseña `profe123` | Menú del profesor con cinco opciones |
| 3 | Usuario `ana` / contraseña incorrecta | Mensaje `Credenciales incorrectas` |
| 4 | Pulsar **Ingresar** sin datos | Mensaje `Ingrese usuario y contraseña` |
| 5 | Estudiante pulsa **Consultar calificaciones** | Tabla solo con las asignaturas y notas de ese estudiante |
| 6 | Profesor abre **Estudiantes** | Tabla con ID, nombre, apellido, carrera, edad y promedio |
| 7 | Profesor abre **Asignaturas** | Tabla con ID, nombre y créditos |
| 8 | Seleccionar estudiante y asignatura, nota `8.5`, **Registrar** | Mensaje de éxito; la nota aparece en la consulta general y en phpMyAdmin |
| 9 | Nota `-1` | Mensaje `La calificación debe estar entre 0 y 10` |
| 10 | Nota `11` | Mensaje `La calificación debe estar entre 0 y 10` |
| 11 | Nota `abc` | Mensaje `Ingrese una calificación numérica` |
| 12 | Registrar de nuevo el mismo estudiante y asignatura | Mensaje `Ya existe una nota para ese estudiante y asignatura` |
| 13 | **Registrar** sin elegir estudiante | Mensaje `Seleccione un estudiante` |
| 14 | **Registrar** sin elegir asignatura | Mensaje `Seleccione una asignatura` |
| 15 | Profesor abre **Consultar calificaciones** | Tabla con Estudiante, Asignatura y Calificación de todas las notas |
| 16 | Operación de profesor desde una sesión de estudiante | `Acceso denegado` (rechazado también en el DAO) |
| 17 | **Cerrar sesión** | Ventana de login con los campos vacíos |
| 18 | Ingresar con otra cuenta tras cerrar sesión | Se abre el menú del nuevo perfil |
| 19 | Cerrar la aplicación, abrirla y consultar | Las notas registradas siguen presentes |
| 20 | Detener MySQL e intentar ingresar | Alerta `No se pudo conectar con la base de datos`; la aplicación sigue abierta |

Verificación de persistencia en MySQL:

```sql
SELECT * FROM notas;
```

Las filas registradas siguen presentes después de cerrar y volver a ejecutar la aplicación.

## 11. Seguridad

- **Consultas parametrizadas:** todas las consultas con datos del usuario usan `PreparedStatement`, sin concatenar valores en el SQL (previene inyección SQL).
- **Contraseñas con hash:** se guardan con `SHA2(...,256)` y la comparación se hace en la base de datos. `Usuario` representa la sesión y **no contiene la contraseña**.
- **Credenciales fuera del código:** se leen desde variables de entorno.
- **Recursos JDBC:** `try-with-resources` cierra conexiones, sentencias y resultados aunque ocurra un error.
- **Autorización en dos niveles:** cada controlador comprueba la sesión y el perfil, y cada método del DAO vuelve a validarlo; el perfil proviene de MySQL y no de la interfaz.
- **Sesión:** el usuario autenticado se entrega a cada pantalla con `setUsuario(Usuario)`; al cerrar sesión se descarta la referencia y no se puede volver a pantallas anteriores sin autenticarse.
- **Validación en dos capas:** la nota se valida en Java (numérica, finita y `0 ≤ nota ≤ 10`, lo que también rechaza `NaN`) y en MySQL con `CHECK` y `UNIQUE(estudiante_id, asignatura_id)`.
- **Errores controlados:** los fallos de conexión, datos numéricos, duplicados e integridad referencial se muestran con `Label` o `Alert` sin cerrar la aplicación.

>`SHA2` es una **simplificación didáctica**. En un sistema real se debe usar **Argon2id, bcrypt o PBKDF2 con salt**. 
> No utilizar datos ni contraseñas reales.

## 12. Solución de problemas
| Mensaje | Causa probable | Qué revisar |
|---|---|---|
| No suitable driver | Falta el driver o el módulo no lo declara | Verificar la dependencia `mysql-connector-j` en `pom.xml`, recargar Maven y revisar `module-info.java` (`requires com.mysql.cj`) |
| Access denied for user | Credenciales incorrectas | Revisar `MYSQL_USER` y `MYSQL_PASSWORD` en la configuración de ejecución o en la terminal |
| Communications link failure | Servidor apagado o puerto distinto | Iniciar MySQL (en MySQL Workbench o XAMPP) y comprobar el puerto 3306 |
| Unknown database 'instituto'| Base de datos no creada | Ejecutar `sql/instituto.sql` en **MySQL Workbench** o en **XAMPP (phpMyAdmin)** |
| Table 'instituto.usuarios' doesn't exist | Script SQL no ejecutado | Ejecutar `sql/instituto.sql` en **MySQL Workbench** o en **XAMPP (phpMyAdmin)** |
| Siempre aparece `Credenciales incorrectas` | Cuentas no cargadas o contraseña mal escrita | Verificar `SELECT * FROM usuarios;` y los datos de [cuentas de prueba](#8-cuentas-de-prueba) |
| Las restricciones `CHECK` no se aplican | MySQL anterior a 8.0.16 | Actualizar a MySQL 8.0.16 o posterior (tanto en Workbench como en XAMPP) |
| `Error: JavaFX runtime components are missing` | Se ejecutó `HelloApplication` sin el módulo JavaFX | Ejecutar desde `Launcher` o con `mvn javafx:run` |

---
> ***Autor:** Melva Suarez*  
> ***Link repositorio:** [Instituto](https://github.com/MelvaSuarez29/instituto-jdbc-login.git)*   
> El siguiente proyecto se realizó con fines académicos e implementa autenticación por usuario y contraseña, autorización por perfil (estudiante y profesor) 
> y registro de calificaciones con interfaz gráfica en JavaFX, JDBC y MySQL. 
> No incluye datos ni credenciales reales. El promedio anterior de los estudiantes no se actualiza en este taller.