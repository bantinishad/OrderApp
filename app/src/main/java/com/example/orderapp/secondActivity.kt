package com.example.orderapp

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.MainScope



class secondActivity : AppCompatActivity() {



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)

        val order1 = findViewById<TextView>(R.id.order1)
        val order2 = findViewById<TextView>(R.id.order2)
        val order3 = findViewById<TextView>(R.id.order3)
        val order4 = findViewById<TextView>(R.id.order4)




        val food1 = intent.getStringExtra(MainActivity.key1)
        val food2 = intent.getStringExtra(MainActivity.key2)
        val food3 = intent.getStringExtra(MainActivity.key3)
        val food4 = intent.getStringExtra(MainActivity.key4)


        order1.text = food1.toString()
        order2.text = food2.toString()
        order3.text = food3.toString()
        order4.text = food4.toString()





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}