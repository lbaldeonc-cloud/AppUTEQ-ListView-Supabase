package ec.edu.uteq.apputeq.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

/** Abre un enlace en el navegador (o en la app de YouTube si está instalada) mediante un Intent. */
fun abrirEnlace(context: Context, url: String?) {
    if (url.isNullOrBlank()) {
        Toast.makeText(context, "Enlace no disponible", Toast.LENGTH_SHORT).show()
        return
    }
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    try {
        context.startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(context, "No hay una aplicación para abrir el enlace", Toast.LENGTH_SHORT).show()
    }
}

/** Devuelve solo la parte de la fecha (yyyy-MM-dd) si viene con hora. */
fun soloFecha(fecha: String?): String = fecha?.take(10) ?: ""
