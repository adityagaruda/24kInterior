package com.example.a24kinteriorapp.Adapetr

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.a24kinteriorapp.PropertyDetailsActivity
import com.example.a24kinteriorapp.R
import com.example.a24kinteriorapp.model.PropertyModel

class PostPropertyAdapter(
    private val list: List<PropertyModel>
) : RecyclerView.Adapter<PostPropertyAdapter.PropertyViewHolder>() {
    inner class PropertyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val imgProperty: ImageView =
            itemView.findViewById(R.id.imgProperty)

        val tvTitle: TextView =
            itemView.findViewById(R.id.tvTitle)

        val tvLocation: TextView =
            itemView.findViewById(R.id.tvLocation)

        val tvDetails: TextView =
            itemView.findViewById(R.id.tvDetails)

        val btnCall: Button =
            itemView.findViewById(R.id.btnCall)

        val btnWhatsapp: Button =
            itemView.findViewById(R.id.btnWhatsapp)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PropertyViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_post_property,
                parent,
                false
            )

        return PropertyViewHolder(view)
    }

    override fun onBindViewHolder(holder: PropertyViewHolder, position: Int) {

        val item = list[position]

        holder.imgProperty.setImageResource(item.image)
        holder.tvTitle.text = item.title
        holder.tvLocation.text = item.location
        holder.tvDetails.text = item.details

        holder.itemView.setOnClickListener {
            val intent = Intent(
                holder.itemView.context,
                PropertyDetailsActivity::class.java
            )

            intent.putExtra("image", item.image)
            intent.putExtra("title", item.title)
            intent.putExtra("location", item.location)
            intent.putExtra("details", item.details)

            holder.itemView.context.startActivity(intent)
        }

        holder.btnCall.setOnClickListener {
            Toast.makeText(
                holder.itemView.context,
                "Call Clicked",
                Toast.LENGTH_SHORT
            ).show()
        }

        holder.btnWhatsapp.setOnClickListener {
            Toast.makeText(
                holder.itemView.context,
                "WhatsApp Clicked",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount(): Int = list.size
}