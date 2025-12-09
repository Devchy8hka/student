package com.example.fruit_hub.adapter
import android.content.Context
import android.text.Layout
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fruit_hub.R
import com.example.fruit_hub.adapter.MyData
import com.example.fruit_hub.Home

class My_recycler_01 (val context: Context, val list: ArrayList<MyData>): RecyclerView.Adapter<My_recycler_01.MyVH>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyVH {
        val root = LayoutInflater.from(context).inflate(R.layout.adapter_vertical, parent, false)
        return MyVH(root)
    }

    override fun onBindViewHolder(
        holder: MyVH,
        position: Int
    ) {
        holder.image.setImageResource(list[position].img)
        holder.textOpisanie.setText(list[position].opisanie)
        holder.textCena.setText(list[position].cena)


    }

    override fun getItemCount(): Int {

        return list.size

    }

    class MyVH (itemView: View): RecyclerView.ViewHolder(itemView) {

        val image: ImageView = itemView.findViewById(R.id.image_02)
        val textOpisanie: TextView = itemView.findViewById(R.id.opisanie_01)
        val textCena: TextView = itemView.findViewById(R.id.price_01)
    }
}