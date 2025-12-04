package com.adrig.ejerciciosclase2.viewmodel

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.adrig.ejerciciosclase2.R

class AlumneAdapter(private val list: MutableList<AlumneItem>, private val onItemClick: (AlumneItem) -> Unit) : RecyclerView.Adapter<AlumneAdapter.ViewHolder>() {

    // create new views
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        //inflates the card_view_design view
        //that is used to hold list item
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.alumne, parent, false)

        return ViewHolder(view)
    }

    // binds the list items to a view
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        // sets the text to the textview from our itemHolder class
        holder.alumno.text = item.alumne
        holder.curso.text = item.curso
        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

    // return the number of the items in the list
    override fun getItemCount(): Int {
        return list.size
    }

    // Holds the views for adding it to image and text
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val alumno: TextView = itemView.findViewById(R.id.alumno)
        val curso: TextView = itemView.findViewById(R.id.curso)

    }

}
