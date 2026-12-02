package ec.edu.uteq.apputeq.ui

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import ec.edu.uteq.apputeq.R
import ec.edu.uteq.apputeq.data.VideoYoutube

class VideosAdapter(context: Context, private val videos: List<VideoYoutube>) :
    ArrayAdapter<VideoYoutube>(context, 0, videos) {

    private class ViewHolder(v: View) {
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val portada: ImageView = v.findViewById(R.id.imgPortada)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_video, parent, false).also { it.tag = ViewHolder(it) }
        val h = vista.tag as ViewHolder
        val v = videos[position]

        h.titulo.text = v.titulo
        h.fecha.text = context.getString(R.string.publicado_el, soloFecha(v.fechaPublicacion))
        h.enlace.text = v.url

        Glide.with(context)
            .load(v.portada)
            .placeholder(R.drawable.youtube_uteq)
            .error(R.drawable.youtube_uteq)
            .into(h.portada)

        // Se abre el video al tocar el enlace o la portada
        h.enlace.setOnClickListener { abrirEnlace(context, v.url) }
        h.portada.setOnClickListener { abrirEnlace(context, v.url) }
        return vista
    }
}
