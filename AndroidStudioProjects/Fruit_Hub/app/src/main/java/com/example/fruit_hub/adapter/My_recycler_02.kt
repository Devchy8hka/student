package com.example.fruit_hub.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fruit_hub.R

class My_recycler_02 (val context: Context, val list: ArrayList<MyData_01>): RecyclerView.Adapter<My_recycler_02.MyVH>() {

    class MyVH (itemView: View): RecyclerView.ViewHolder(itemView) {

        val image: ImageView = itemView.findViewById(R.id.image_01)
        val textOpisanie: TextView = itemView.findViewById(R.id.opisanie)
        val textCena: TextView = itemView.findViewById(R.id.price)


    }


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): My_recycler_02.MyVH {
        val root = LayoutInflater.from(context).inflate(R.layout.adapter_horizontal, parent, false)
        return MyVH(root)
    }

    override fun onBindViewHolder(holder: MyVH, position: Int) {
        holder.image.setImageResource(list[position].img_02)
        holder.textOpisanie.setText(list[position].opisanie_02)
        holder.textCena.setText(list[position].cena_02)
    }

    override fun getItemCount(): Int {
        return list.size
    }


}