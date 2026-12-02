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
2. En `local.properties` (raíz del proyecto) agrega:
   ```properties
   SUPABASE_URL=https://TU-PROYECTO.supabase.co
   SUPABASE_KEY=TU_ANON_KEY
   ```
3. *Sync Gradle* y ejecuta la app.

> `local.properties` está en `.gitignore`, así tu clave no se sube a GitHub.

## Columnas esperadas
Los nombres de columna están en `app/src/main/java/ec/edu/uteq/apputeq/data/Modelos.kt`.
Si tus tablas usan otros nombres, cambia solo el `@SerialName("...")` (y el nombre de la
columna en `order(...)` de `SupabaseRepositorio.kt` si es la de fecha/año/mes).

```sql
create table noticias (
  id bigint generated always as identity primary key,
  categoria text, titular text, imagen text,
  fecha_publicacion date, url text
);
create table videos_youtube (
  id bigint generated always as identity primary key,
  titulo text, portada text, fecha_publicacion date, url text
);
create table revistas (
  id bigint generated always as identity primary key,
  titulo text, portada text, anio int, mes int, url text
);
-- Lectura pública con la anon key
alter table noticias enable row level security;
alter table videos_youtube enable row level security;
alter table revistas enable row level security;
create policy "lectura" on noticias for select using (true);
create policy "lectura" on videos_youtube for select using (true);
create policy "lectura" on revistas for select using (true);
```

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

## Capturas
Coloca aquí las capturas de las tres interfaces en funcionamiento (`capturas/`).
