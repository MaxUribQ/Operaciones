package com.example.operaciones

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


class Resultados : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultados)

        val tvResultado = findViewById<TextView>(R.id.tvResultado)
        val resultado = intent.getDoubleExtra("resultado", 0.0)
        tvResultado.text = resultado.toString()

    }
}