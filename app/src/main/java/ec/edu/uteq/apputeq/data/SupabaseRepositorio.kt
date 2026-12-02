package ec.edu.uteq.apputeq.data

import ec.edu.uteq.apputeq.BuildConfig
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import io.github.jan.supabase.serializer.KotlinXSerializer
import kotlinx.serialization.json.Json

object SupabaseRepositorio {

    private val cliente by lazy {
        createSupabaseClient(
            supabaseUrl = BuildConfig.SUPABASE_URL,
            supabaseKey = BuildConfig.SUPABASE_KEY
        ) {
            defaultSerializer = KotlinXSerializer(Json { ignoreUnknownKeys = true })
            install(Postgrest)
        }
    }

    /** Últimas 10 noticias, de la más reciente a la más antigua. */
    suspend fun obtenerNoticias(): List<Noticia> =
        cliente.from("noticias").select {
            order("fecha_publicacion", Order.DESCENDING)
            limit(10)
        }.decodeList<Noticia>()

    /** Últimos 10 videos de resúmenes semanales. */
    suspend fun obtenerVideos(): List<VideoYoutube> =
        cliente.from("videos_youtube").select {
            order("fecha_publicacion", Order.DESCENDING)
            limit(10)
        }.decodeList<VideoYoutube>()

    /** Últimas 10 revistas, ordenadas por año y mes descendente. */
    suspend fun obtenerRevistas(): List<Revista> =
        cliente.from("revistas").select {
            order("anio", Order.DESCENDING)
            order("mes", Order.DESCENDING)
            limit(10)
        }.decodeList<Revista>()
}
