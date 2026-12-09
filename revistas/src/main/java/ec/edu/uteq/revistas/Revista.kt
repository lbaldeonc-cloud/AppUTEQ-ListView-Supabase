package ec.edu.uteq.revistas

import org.json.JSONObject

/** Modelo de una revista devuelta por journals.php */
data class Revista(
    val id: String,
    val nombre: String,
    val sigla: String,
    val portada: String,
    val descripcion: String
) {
    companion object {
        fun desde(j: JSONObject) = Revista(
            id = j.optString("journal_id"),
            nombre = j.optString("name"),
            sigla = j.optString("abbreviation"),
            portada = j.optString("portada"),
            descripcion = j.optString("description")
        )
    }
}
