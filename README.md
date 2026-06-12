# ListaEstudiantes

Aplicación Android nativa desarrollada en **Kotlin** que permite consultar información de alumnos almacenada en una base de datos **Supabase** mediante su SDK oficial, y mostrar los registros en un **ListView** utilizando un diseño personalizado para cada elemento.

---

## Descripción

La aplicación se conecta a una base de datos Supabase y obtiene la información de la tabla `alumnos`. Los datos recuperados se visualizan mediante un **ListView** con un **Adapter personalizado** (`AlumnoAdapter`), donde cada elemento muestra:

- Fotografía del alumno (con transformación circular usando Glide).
- Nombre completo.
- Correo electrónico (con icono descriptivo).
- Número telefónico (con icono descriptivo).

Además, la interfaz incluye dos **Spinners** para filtrar por semestre y materia, junto con un **ImageView** que muestra el logotipo institucional.

---

## Tecnologías y Componentes Utilizados

| Tecnología / Componente | Descripción |
|--------------------------|-------------|
| Kotlin | Lenguaje de programación principal |
| Supabase SDK | Conexión y consulta a la base de datos |
| Glide (CircleCrop) | Carga dinámica de imágenes con transformación circular |
| ListView | Visualización de la lista de alumnos |
| ArrayAdapter personalizado | Enlace de datos con el diseño del item |
| Spinner | Selección de semestre y materia |
| ImageView | Logotipo institucional, foto del alumno e iconos |
| TextView | Nombres, correo y teléfono |
| LinearLayout | Contenedor principal y agrupación de elementos |
| RelativeLayout | Contenedor del diseño personalizado del item |

---

## Estructura del Proyecto

```
app/src/main/
├── java/edu/uteq/listaestudiantes/
│   ├── Alumno.kt                  # Modelo de datos
│   ├── SupabaseClientHolder.kt    # Cliente Supabase (Singleton)
│   ├── AlumnoAdapter.kt           # Adaptador personalizado del ListView
│   └── MainActivity.kt            # Actividad principal
│
├── res/
│   ├── layout/
│   │   ├── activity_main.xml      # Layout principal de la actividad
│   │   └── item_alumno.xml        # Diseño personalizado de cada item del ListView
│   ├── drawable/
│   │   ├── logo_uteq_200x200px.jpg
│   │   ├── icon_mail_24px.png
│   │   └── icon_call_24px.png
│   └── values/
│       ├── colors.xml
│       ├── strings.xml
│       └── themes.xml
│
└── AndroidManifest.xml
```

---

## Instalación y Configuración

### Prerequisitos

- **Android Studio** (versión más reciente estable).
- **JDK 11** o superior.
- **Dispositivo físico o emulador** con Android 8.0 (API 26) o superior.
- **Cuenta de Supabase** con la tabla `alumnos` configurada.

### Pasos de instalación

**1. Clonar el repositorio:**

```bash
git clone https://github.com/DarwinDevCode/ListaEstudiantesSupabase.git
```

**2. Abrir el proyecto en Android Studio:**

- Ir a `File` → `Open` → Seleccionar la carpeta raíz del proyecto clonado.
- Esperar a que Android Studio indexe el proyecto.

**3. Configurar las credenciales de Supabase:**

Editar el archivo `local.properties` ubicado en la raíz del proyecto y agregar las siguientes líneas con tus credenciales:

```properties
SUPABASE_URL=https://xxxxxxxx.supabase.co
SUPABASE_KEY=tu_clave_publica_de_supabase
```

> **Importante:** El archivo `local.properties` está incluido en `.gitignore` y **NO** se sube al repositorio, garantizando la seguridad de las credenciales.

**4. Sincronizar Gradle:**

- Hacer clic en **"Sync Now"** en la barra de notificación de Android Studio, o ir a `File` → `Sync Project with Gradle Files`.

**5. Ejecutar la aplicación:**

- Conectar un dispositivo Android vía USB o iniciar un emulador desde el AVD Manager.
- Hacer clic en el botón **Run** (▶️) o presionar `Shift + F10`.

---

## Estructura de la Base de Datos

### Tabla `alumnos`

| Campo     | Tipo   | Descripción                        |
|-----------|--------|------------------------------------|
| id        | int    | Identificador único del alumno     |
| foto      | text   | Ruta de la fotografía en Storage   |
| nombres   | text   | Nombres completos                  |
| correo    | text   | Correo electrónico                 |
| paralelo  | text   | Paralelo del estudiante            |
| telefono  | text   | Número telefónico                  |

### Tabla `materias`

| Campo   | Tipo   | Descripción                    |
|---------|--------|--------------------------------|
| id      | int    | Identificador único            |
| nombre  | text   | Nombre de la materia           |
| nivel   | int    | Nivel/semestre de la materia   |

---

## Seguridad de Credenciales

Las credenciales de Supabase **no** están escritas directamente en el código fuente. Se almacenan en el archivo `local.properties` y son leídas por Gradle durante la compilación para generar campos en `BuildConfig`:

```kotlin
// SupabaseClientHolder.kt
object SupabaseClientHolder {
    val client: SupabaseClient by lazy {
        createSupabaseClient(
            supabaseUrl = BuildConfig.SUPABASE_URL,
            supabaseKey = BuildConfig.SUPABASE_KEY
        ) {
            install(Postgrest)
        }
    }
}
```

---

## 📸 Capturas de Pantalla

<img width="1485" height="934" alt="image" src="https://github.com/user-attachments/assets/8afc1706-312d-4873-94dd-9f3f1fee8682" />

<img width="1280" height="2856" alt="image" src="https://github.com/user-attachments/assets/f9a4007e-7046-4a8e-9838-a1fa7a85a745" />

---

## Autor

- **Darwin Sánchez** — 6to Semestre — Aplicaciones Móviles

---

## Licencia

Proyecto académico — Universidad Técnica Estatal de Quevedo (UTEQ).
