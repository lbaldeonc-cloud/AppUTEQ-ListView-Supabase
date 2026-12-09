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

---

# App 2 · Revistas científicas UTEQ (RecyclerView + Volley + Glide)

Módulo **`revistas/`** (paquete `ec.edu.uteq.revistas`). Consume los servicios REST del portal de revistas de la UTEQ:

| Pantalla | Servicio | Recibe por Intent |
|---|---|---|
| `RevistasActivity` | `journals.php` | — |
| `IssuesActivity` | `issues.php?j_id={journal_id}` | `journal_id` |
| `PubsActivity` | `pubs.php?i_id={issue_id}` | `issue_id` |
| `HtmlActivity` | galerada HTML (WebView) | `url` |

- Modelos: `Revista.kt`, `Issue.kt`, `Publicacion.kt`. Adaptadores independientes: `RevistaAdapter`, `IssueAdapter`, `PublicacionAdapter`.
- Servicio común Volley: `Api.kt` (una sola `RequestQueue`, tags, reintentos, mensajes de error).
- Tocar un artículo muestra el **resumen**; **PDF** se descarga con `DownloadManager`; **HTML** se abre en un WebView restringido al dominio de la UTEQ.
- Estados: cargando, sin resultados, sin conexión / error del servidor, y **tocar para reintentar**.
- Sin IDs fijos: todo se navega con los IDs que devuelve el servicio.

**APK:** rama [`apk`](../../tree/apk) → `RevistasUTEQ.apk` · **Informe PDF:** [`docs/Informe_App_Revistas_UTEQ.pdf`](docs/Informe_App_Revistas_UTEQ.pdf) · **Muestras JSON:** [`docs/ws/`](docs/ws)

### Capturas (emulador Android 14)

| Revistas | Ediciones | Artículos |
|---|---|---|
| ![](capturas_revistas/1_revistas.png) | ![](capturas_revistas/2_ediciones.png) | ![](capturas_revistas/3_articulos.png) |

| Resumen | HTML | PDF descargado |
|---|---|---|
| ![](capturas_revistas/4_resumen.png) | ![](capturas_revistas/5_html.png) | ![](capturas_revistas/6_pdf_notificacion.png) |

| Sin conexión | Reintento | Regreso (Atrás) |
|---|---|---|
| ![](capturas_revistas/8_sin_conexion.png) | ![](capturas_revistas/9_reintento_ok.png) | ![](capturas_revistas/7_regreso_ediciones.png) |
