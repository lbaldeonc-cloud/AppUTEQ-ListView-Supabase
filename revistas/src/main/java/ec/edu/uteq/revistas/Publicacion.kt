package ec.edu.uteq.revistas

import org.json.JSONObject

/** Modelo de un artículo devuelto por pubs.php */
data class Publicacion(
    val titulo: String,
    val seccion: String,
    val autores: String,
    val fecha: String,
    val doi: String,
    val resumen: String,
    val pdf: String,
    val html: String
) {
    companion object {
        fun desde(j: JSONObject): Publicacion {
            val lista = j.optJSONArray("authors")
            val autores = (0 until (lista?.length() ?: 0))
                .mapNotNull { lista?.optJSONObject(it)?.optString("nombres") }
                .filter { it.isNotBlank() }
                .joinToString(", ")
            return Publicacion(
                titulo = j.optString("title"),
                seccion = j.optString("section"),
                autores = autores,
                fecha = j.optString("date_published"),
                doi = j.optString("doi"),
                resumen = j.optString("abstract"),
                pdf = formato(j, "PDF"),
                html = formato(j, "HTML")
            )
        }

        /** Busca el formato (galerada) por el campo label: PDF o HTML. */
        private fun formato(j: JSONObject, tipo: String): String {
            val g = j.optJSONArray("galeys") ?: return ""
            for (i in 0 until g.length()) {
                val item = g.optJSONObject(i) ?: continue
                val url = item.optString("UrlViewGalley")
                if (item.optString("label").equals(tipo, true) && Enlaces.seguro(url)) return url
            }
            return ""
        }
    }
}
