# UTEQ Informa — ListView + Supabase SDK (Kotlin)

Aplicación Android nativa (Kotlin) que muestra información institucional de la
Universidad Técnica Estatal de Quevedo consumiendo Supabase con el SDK oficial de Kotlin.

| Pantalla | Tabla Supabase | Orden | Límite |
|---|---|---|---|
| Noticias UTEQ | `noticias` | `fecha_publicacion` desc | 10 |
| YouTube Noticias UTEQ | `videos_youtube` | `fecha_publicacion` desc | 10 |
| Revista Mensual UTEQ | `revistas` | `anio` desc, `mes` desc | 10 |

## Tecnologías
- Kotlin + Android Studio (minSdk 26, targetSdk 35)
- **Supabase Kotlin SDK** (`postgrest-kt` 3.1.4) + Ktor Android
- **ListView** con adaptadores personalizados (`ArrayAdapter` + ViewHolder)
- **Glide** para cargar imágenes desde Internet
- **Intent** `ACTION_VIEW` para abrir noticias, videos (YouTube) y revistas (PDF)
- `BottomNavigationView` para cambiar entre las tres interfaces

## Configuración
1. Abre el proyecto en Android Studio.
2. El proyecto ya trae configurado el Supabase "UTEQ Informa" (`https://ewmlignzwuzkozstmsjk.supabase.co`).
   Si quieres usar otro, en `local.properties` (raíz del proyecto) agrega:
   ```properties
   SUPABASE_URL=https://TU-PROYECTO.supabase.co
   SUPABASE_KEY=TU_ANON_KEY
   ```
3. *Sync Gradle* y ejecuta la app.

> `local.properties` está en `.gitignore`, así tu clave no se sube a GitHub.

## Base de datos (carpeta `supabase/`)
Scripts entregados por el docente. En tu proyecto de Supabase abre **SQL Editor** y ejecútalos en orden:

1. `01_uteq_tablas.sql` – crea las tablas con lectura pública (RLS)
2. `02_insert_noticias.sql` – 37 noticias
3. `03_insert_videos_youtube.sql` – 100 videos
4. `04_insert_revistas.sql` – 70 revistas

Columnas usadas por la app:

| Tabla | Columnas |
|---|---|
| `noticias` | `categoria`, `titulo`, `imagen`, `fecha_publicacion`, `url`, `datos_api` (color de categoría) |
| `videos_youtube` | `titulo`, `imagen`, `fecha_publicacion`, `url` |
| `revistas` | `titulo`, `imagen`, `anio`, `mes`, `url` |

## Estructura
```
app/src/main/java/ec/edu/uteq/apputeq/
├── MainActivity.kt              # BottomNavigation con las 3 pantallas
├── data/
│   ├── Modelos.kt               # Noticia, VideoYoutube, Revista (@Serializable)
│   └── SupabaseRepositorio.kt   # Cliente Supabase y consultas
└── ui/
    ├── ListaFragment.kt         # Fragment base + Noticias/Videos/Revistas
    ├── NoticiasAdapter.kt       # ListView personalizado de noticias
    ├── VideosAdapter.kt         # ListView personalizado de videos
    ├── RevistasAdapter.kt       # Portada izquierda, datos derecha
    └── Utilidades.kt            # abrirEnlace() con Intent
```

## Capturas de la app
Capturas de las tres interfaces en funcionamiento (agregar en la carpeta `capturas/`):

| Noticias | Videos | Revistas |
|---|---|---|
| ![Noticias](capturas/noticias.png) | ![Videos](capturas/videos.png) | ![Revistas](capturas/revistas.png) |

## Diseño de referencia

### 1. Noticias UTEQ
<p>
  <img src="docs/referencia/noticias_1.png" width="32%">
  <img src="docs/referencia/noticias_2.png" width="32%">
  <img src="docs/referencia/noticias_3.png" width="32%">
</p>

### 2. YouTube Noticias UTEQ
<p>
  <img src="docs/referencia/videos_1.png" width="45%">
  <img src="docs/referencia/videos_2.png" width="45%">
</p>

### 3. Revista Mensual UTEQ
<p>
  <img src="docs/referencia/revistas_1.png" width="45%">
  <img src="docs/referencia/revistas_2.png" width="45%">
</p>

## APK
El APK se compila automáticamente con GitHub Actions en cada push y se publica en la rama
[`apk`](../../tree/apk) (archivo `AppUTEQ.apk`).
