package com.example.operaciones


import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import android.content.Intent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


class Operaciones : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_operaciones)

        val etNumero1 = findViewById<EditText>(R.id.etNumero1)
        val etNumero2 = findViewById<EditText>(R.id.etNumero2)

        val btnSuma = findViewById<Button>(R.id.btnSuma)
        val btnResta = findViewById<Button>(R.id.btnResta)
        val btnMultiplicacion = findViewById<Button>(R.id.btnMultiplicacion)
        val btnDivision = findViewById<Button>(R.id.btnDivision)

        fun obtenerNumeros(): Pair<Double, Double>? {
            val n1 = etNumero1.text.toString()
            val n2 = etNumero2.text.toString()

            if (n1.isEmpty() || n2.isEmpty()) {
                Toast.makeText(this, "Ingrese ambos números", Toast.LENGTH_SHORT).show()
                return null
            }

            return Pair(n1.toDouble(), n2.toDouble())
        }

        btnSuma.setOnClickListener {
            obtenerNumeros()?.let {
                val resultado = it.first + it.second
                irAResultado(resultado)
            }
        }

        btnResta.setOnClickListener {
            obtenerNumeros()?.let {
                val resultado = it.first - it.second
                irAResultado(resultado)
            }
        }

        btnMultiplicacion.setOnClickListener {
            obtenerNumeros()?.let {
                val resultado = it.first * it.second
                irAResultado(resultado)
            }
        }

        btnDivision.setOnClickListener {
            obtenerNumeros()?.let {
                if (it.second == 0.0) {
                    Toast.makeText(this, "No se puede dividir entre 0", Toast.LENGTH_SHORT).show()
                } else {
                    val resultado = it.first / it.second
                    irAResultado(resultado)
                }
            }
        }
    }

    private fun irAResultado(resultado: Double) {
        val intent = Intent(this, Resultados::class.java)
        intent.putExtra("resultado", resultado)
        startActivity(intent)
    }

}
