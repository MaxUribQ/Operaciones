package com.example.operaciones

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.content.Intent

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnOperaciones = findViewById<Button>(R.id.btnOperaciones)

        btnOperaciones.setOnClickListener {
            val intent = Intent(this, Operaciones::class.java)
            startActivity(intent)
        }
    }
}