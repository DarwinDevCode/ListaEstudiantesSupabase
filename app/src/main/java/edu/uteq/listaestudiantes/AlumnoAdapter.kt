package edu.uteq.listaestudiantes

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide

class AlumnoAdapter(context: Context, private val alumnos: List<Alumno>) :
    ArrayAdapter<Alumno>(context, 0, alumnos) {

    private val supabaseStorageUrl = "https://rfikxhubuuxbgsiwlbsl.supabase.co/storage/v1/object/public"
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
        viewHolder.txtCorreo.text = alumno.correo ?: "Sin correo"
        viewHolder.txtTelefono.text = alumno.telefono ?: "Sin teléfono"

        val imageUrl = if (!alumno.foto.isNullOrEmpty()) {
            supabaseStorageUrl + alumno.foto
        } else ""

        Glide.with(context)
            .load(imageUrl)
            .circleCrop()
            .placeholder(android.R.color.darker_gray)
            .error(android.R.color.holo_red_light)
            .into(viewHolder.imgFoto)
        return view
    }
}