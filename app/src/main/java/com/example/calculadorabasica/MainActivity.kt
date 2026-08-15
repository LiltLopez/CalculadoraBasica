package com.example.calculadorabasica

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.pow
import kotlin.math.sqrt

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val edtNumero1 = findViewById<EditText>(R.id.edtNumero1)
        val edtNumero2 = findViewById<EditText>(R.id.edtNumero2)
        val spOperacion = findViewById<Spinner>(R.id.spOperacion)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        ArrayAdapter.createFromResource(
            this,
            R.array.operaciones,
            android.R.layout.simple_spinner_item
        ).also { adapter ->

            adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
            )

            spOperacion.adapter = adapter
        }

        btnCalcular.setOnClickListener {

            try {

                val n1 = edtNumero1.text.toString().toDouble()

                val operacion =
                    spOperacion.selectedItem.toString()

                var resultado = 0.0

                when (operacion) {

                    "Suma" -> {
                        val n2 = edtNumero2.text.toString().toDouble()
                        resultado = n1 + n2
                    }

                    "Resta" -> {
                        val n2 = edtNumero2.text.toString().toDouble()
                        resultado = n1 - n2
                    }

                    "Multiplicación" -> {
                        val n2 = edtNumero2.text.toString().toDouble()
                        resultado = n1 * n2
                    }

                    "División" -> {

                        val n2 = edtNumero2.text.toString().toDouble()

                        if (n2 == 0.0) {

                            Toast.makeText(
                                this,
                                getString(R.string.error_division_cero),
                                Toast.LENGTH_SHORT
                            ).show()

                            return@setOnClickListener
                        }

                        resultado = n1 / n2
                    }

                    "Exponente" -> {
                        val n2 = edtNumero2.text.toString().toDouble()
                        resultado = n1.pow(n2)
                    }

                    "Raíz cuadrada" -> {
                        resultado = sqrt(n1)
                    }
                }

                txtResultado.text =
                    "${getString(R.string.resultado)} $resultado"

                guardarHistorial(
                    "$operacion = $resultado"
                )

            } catch (e: Exception) {

                Toast.makeText(
                    this,
                    getString(R.string.error_numero),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun guardarHistorial(
        texto: String
    ) {

        openFileOutput(
            "historial.txt",
            MODE_APPEND
        ).use {

            it.write(
                "$texto\n".toByteArray()
            )
        }
    }
}