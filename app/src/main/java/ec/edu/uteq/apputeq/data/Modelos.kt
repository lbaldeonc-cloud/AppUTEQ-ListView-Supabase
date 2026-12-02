package ec.edu.uteq.apputeq.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/*
 * Modelos de las tablas de Supabase.
 * Si en tu base de datos las columnas tienen otro nombre,
 * cambia solo el valor de @SerialName("...").
 */

@Serializable
data class Noticia(
    val id: Long? = null,
    @SerialName("categoria") val categoria: String? = null,
    @SerialName("titular") val titular: String? = null,
    @SerialName("imagen") val imagen: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    @SerialName("url") val url: String? = null
)

@Serializable
data class VideoYoutube(
    val id: Long? = null,
    @SerialName("titulo") val titulo: String? = null,
    @SerialName("portada") val portada: String? = null,
    @SerialName("fecha_publicacion") val fechaPublicacion: String? = null,
    @SerialName("url") val url: String? = null
)

@Serializable
data class Revista(
    val id: Long? = null,
    @SerialName("titulo") val titulo: String? = null,
    @SerialName("portada") val portada: String? = null,
    @SerialName("anio") val anio: Int? = null,
    @SerialName("mes") val mes: Int? = null,
    @SerialName("url") val url: String? = null
)
