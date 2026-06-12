package edu.uteq.listaestudiantes

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CircleCrop
import com.bumptech.glide.request.RequestOptions

class AlumnoAdapter(context: Context, private val alumnos: List<Alumno>) :
    ArrayAdapter<Alumno>(context, 0, alumnos) {

    private class ViewHolder(view: View) {
        val imgFoto: ImageView = view.findViewById(R.id.imgFoto)
        val txtNombres: TextView = view.findViewById(R.id.txtNombres)
        val txtCorreo: TextView = view.findViewById(R.id.txtCorreo)
        val txtTelefono: TextView = view.findViewById(R.id.txtTelefono)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View
        val viewHolder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_alumno, parent, false)
            viewHolder = ViewHolder(view)
            view.tag = viewHolder
        } else {
            view = convertView
            viewHolder = view.tag as ViewHolder
        }

        val alumno = alumnos[position]

        viewHolder.txtNombres.text = alumno.nombres
        viewHolder.txtCorreo.text = alumno.correo.ifEmpty { "Sin correo" }
        viewHolder.txtTelefono.text = alumno.telefono.ifEmpty { "Sin teléfono" }

        val imageUrl = "https://sga.uteq.edu.ec" + alumno.foto;

        Glide.with(context)
            .load(imageUrl)
            .apply(RequestOptions.bitmapTransform(CircleCrop()))
            .placeholder(android.R.color.darker_gray)
            .error(android.R.color.holo_red_light)
            .into(viewHolder.imgFoto)

        return view
    }
}