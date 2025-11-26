package com.example.minicalculadora

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
// import android.widget.Spinner // No lo importamos para evitar ambigüedad, usaremos el nombre completo
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout

// Este es el nombre de TU clase
class Spinner : AppCompatActivity() {

    // Declarar todas las vistas
    private lateinit var tilNum1: TextInputLayout
    private lateinit var tilNum2: TextInputLayout
    // Para evitar confusión, usamos el nombre completo de la clase del componente Spinner de Android
    private lateinit var spOperaciones: android.widget.Spinner
    private lateinit var btnCalcular: Button
    private lateinit var tvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_spinner)

        // Inicializar las vistas (¡Asegúrate de que los IDs son correctos!)
        tilNum1 = findViewById(R.id.tilspNum1)
        tilNum2 = findViewById(R.id.tilspNum2)
        spOperaciones = findViewById(R.id.spOperaciones)
        btnCalcular = findViewById(R.id.btnspCalcular)
        tvResultado = findViewById(R.id.tvspResultado)

        // --- Configuración Obligatoria del Spinner ---
        val operaciones = arrayOf("Sumar", "Restar", "Multiplicar", "Dividir")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, operaciones)
        spOperaciones.adapter = adapter
        // --- Fin de la configuración ---

        // Configurar el listener del botón
        btnCalcular.setOnClickListener {
            realizarCalculo()
        }
    }

    private fun realizarCalculo() {
        val n1 = tilNum1.editText?.text.toString().toDoubleOrNull() ?: 0.0
        val n2 = tilNum2.editText?.text.toString().toDoubleOrNull() ?: 0.0
        var resultadoCalculado = 0.0

        // Obtenemos la opción seleccionada DEL SPINNER DIRECTAMENTE
        val operacionSeleccionada = spOperaciones.selectedItem.toString()

        // Comparamos la opción seleccionada con un `if`
        if (operacionSeleccionada == "Sumar") {
            resultadoCalculado = n1 + n2
        } else if (operacionSeleccionada == "Restar") {
            resultadoCalculado = n1 - n2
        } else if (operacionSeleccionada == "Multiplicar") {
            resultadoCalculado = n1 * n2
        } else if (operacionSeleccionada == "Dividir") {
            if (n2 != 0.0) {
                resultadoCalculado = n1 / n2
            } else {
                tvResultado.text = "Error: División por cero"
                return
            }
        }

        tvResultado.text = "$operacionSeleccionada = $resultadoCalculado"
    }
}
