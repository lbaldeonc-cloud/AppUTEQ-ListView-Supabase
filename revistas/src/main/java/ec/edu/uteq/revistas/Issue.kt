package ec.edu.uteq.revistas

import org.json.JSONObject

/** Modelo de una edición (volumen/número) devuelta por issues.php */
data class Issue(
    val id: String,
    val titulo: String,
    val volumen: String,
    val numero: String,
    val anio: String,
    val fecha: String,
    val doi: String,
    val portada: String
) {
    companion object {
        fun desde(j: JSONObject) = Issue(
            id = j.optString("issue_id"),
            titulo = j.optString("title"),
            volumen = j.optString("volume"),
            numero = j.optString("number"),
            anio = j.optString("year"),
            fecha = j.optString("date_published"),
            doi = j.optString("doi"),
            portada = j.optString("cover")
        )
    }
}
