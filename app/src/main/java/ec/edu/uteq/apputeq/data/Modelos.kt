package ec.edu.uteq.apputeq.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

/*
 * Modelos de las tablas de Supabase (según 01_uteq_tablas.sql).
 * Si en tu base de datos las columnas tienen otro nombre,
 * cambia solo el valor de @SerialName("...").
 */

@Serializable
data class Noticia(
    val id: Long? = null,
    @SerialName("categoria") val categoria: String? = null,
    @SerialName("titulo") val titular: String? = null,
    @SerialName("imagen") val imagen: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    @SerialName("url") val url: String? = null,
    @SerialName("datos_api") val datosApi: JsonObject? = null
) {
    /** Color de la categoría que envía la API de la UTEQ (ej. "#5A884B"). */
    val colorCategoria: String?
        get() = runCatching {
            datosApi?.get("objCategoriaNotc")?.jsonObject
                ?.get("gtColorIdentf")?.jsonPrimitive?.contentOrNull
        }.getOrNull()
}

@Serializable
data class VideoYoutube(
    val id: Long? = null,
    @SerialName("titulo") val titulo: String? = null,
    @SerialName("imagen") val portada: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    @SerialName("url") val url: String? = null
)

@Serializable
data class Revista(
    val id: Long? = null,
    @SerialName("titulo") val titulo: String? = null,
    @SerialName("imagen") val portada: String? = null,
    @SerialName("anio") val anio: Int? = null,
    @SerialName("mes") val mes: Int? = null,
    @SerialName("url") val url: String? = null
)
