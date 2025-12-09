package com.example.clicker

import android.media.MediaPlayer
import android.os.Bundle
import android.os.CountDownTimer
import android.provider.MediaStore
import android.view.View
import android.widget.ProgressBar
import android.widget.RatingBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible



class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {


        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


    }

    var chet = 0

    fun butter(view: View) {
        val prog: ProgressBar=findViewById(R.id.progressBar)
        val rat: RatingBar=findViewById(R.id.ratingBar2)
        val pobeda: TextView=findViewById(R.id.pobeda)
        val proeb01: TextView=findViewById(R.id.proeb01)
        val shet_01: TextView=findViewById(R.id.shet_01)
        val shet_1: TextView=findViewById(R.id.shet_1)


        
        prog.progress +=5
        if(prog.progress == 100) {
            rat.rating += 1

            prog.progress = 50
            object : CountDownTimer(1500,1000) {
                override fun onFinish() {
                    pobeda.isVisible = false
                    proeb01.isVisible = false

                }

                override fun onTick(millisUntilFinished: Long) {
                    pobeda.isVisible = true
                    proeb01.isVisible = true
                }
            }
                .start()

        }
        if(rat.rating.toInt() == 5) {
            rat.rating = 0F
            chet += 1
            shet_01.text = chet.toString()
            shet_1.text = chet.toString()
        }
    }

    var chet_01 = 0

    fun butterr(view: View) {
        val prog: ProgressBar=findViewById(R.id.progressBar)
        val rat: RatingBar=findViewById(R.id.ratingBar)
        val pobeda2: TextView=findViewById(R.id.pobeda2)
        val proeb: TextView=findViewById(R.id.proeb)
        val shet_02: TextView=findViewById(R.id.shet_02)
        val shet_2: TextView=findViewById(R.id.shet_2)

        prog.progress -= 5

        if(prog.progress == 0) {
            rat.rating +=1
            prog.progress = 50
            object: CountDownTimer (1500, 1000) {
                override fun onFinish() {
                    pobeda2.isVisible = false
                    proeb.isVisible = false

                }



                override fun onTick(millisUntilFinished: Long) {
                    pobeda2.isVisible = true
                    proeb.isVisible = true
                }
            }
                .start()

        }
        if(rat.rating.toInt() == 5) {
            rat.rating = 0F
            chet_01 += 1
            shet_02.text = chet_01.toString()
            shet_2.text = chet_01.toString()
        }







    }
}