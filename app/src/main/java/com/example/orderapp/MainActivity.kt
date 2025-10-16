package com.example.orderapp

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.Job
import java.security.Key

class MainActivity : AppCompatActivity() {
    companion object{
        const val key1 = "order1"
        const val key2 = "order2"
        const val  key3 = "order3"
        const val key4 = "order4"



    }
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val ordernow = findViewById<Button>(R.id.btn)

        val et1 = findViewById<EditText>(R.id.et1)

        val et2 = findViewById<EditText>(R.id.et2)
        val et3 = findViewById<EditText>(R.id.et3)
        val et4 = findViewById<EditText>(R.id.et4)
        ordernow.setOnClickListener {

            val order1  = et1.text.toString()
            val order2 = et2.text.toString()
             val   order3 = et3.text.toString()
            val order4 = et4.text.toString()

            val intent = Intent(applicationContext, secondActivity::class.java)

            intent.putExtra(key1,order1)
            intent.putExtra(key2, order2)
            intent.putExtra(key3, order3)
            intent.putExtra(key4,order4)




            startActivity(intent)

        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}