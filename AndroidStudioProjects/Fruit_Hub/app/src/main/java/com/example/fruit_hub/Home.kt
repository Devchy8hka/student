package com.example.fruit_hub

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.fruit_hub.adapter.MyMenu
import com.example.fruit_hub.adapter.MyMenu_01
import com.example.fruit_hub.adapter.My_recycler_01
import com.example.fruit_hub.adapter.My_recycler_02


class Home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val myrec: RecyclerView = this.findViewById(R.id.horizontal_rec)
        myrec.adapter = My_recycler_01(this, MyMenu().list)

        val myrec2: RecyclerView = this.findViewById(R.id.vertical_rec)
        myrec2.adapter = My_recycler_02(this, MyMenu_01().list)



    }
}