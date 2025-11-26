package com.example.minicalculadora

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton // ¡IMPORTANTE! Importar la clase correcta
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout

class RadioButtons : AppCompatActivity() {
    private lateinit var tilNum1: TextInputLayout
    private lateinit var tilNum2: TextInputLayout
    private lateinit var rbSumar: RadioButton // <-- CORREGIDO: Tipo de dato
    private lateinit var rbRestar: RadioButton // <-- CORREGIDO: Tipo de dato
    private lateinit var btnrbCalcular: Button
    private lateinit var tvrbResultado: TextView

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_radio_buttons)

        // Inicialización de las vistas
        tilNum1 = findViewById(R.id.tilrbNum1)
        tilNum2 = findViewById(R.id.tilrbNum2)
        rbSumar = findViewById(R.id.rbSumar)
        rbRestar = findViewById(R.id.rbRestar)
        btnrbCalcular = findViewById(R.id.btnrbCalcular)
        // CORREGIDO: El ID debe coincidir con el XML (probablemente con 'R' mayúscula)
        tvrbResultado = findViewById(R.id.tvrbResultado)

        // CORREGIDO: El listener del botón debe estar activo
        btnrbCalcular.setOnClickListener {
            realizarCalculo()
        }
    }

    private fun realizarCalculo() {
        // Obtener el texto y convertirlo a Double, controlando que no esté vacío
        val n1 = tilNum1.editText?.text.toString().toDoubleOrNull() ?: 0.0
        val n2 = tilNum2.editText?.text.toString().toDoubleOrNull() ?: 0.0

        var resultadoCalculado = 0.0
        var operacion = ""

        if (rbSumar.isChecked) {
            resultadoCalculado = n1 + n2
            operacion = "Suma"
        } else if (rbRestar.isChecked) { // Se usa "else if" para una mejor lógica
            resultadoCalculado = n1 - n2
            operacion = "Resta"
        }

        // Mostrar el resultado en el TextView
        tvrbResultado.text = "$operacion = $resultadoCalculado"
    }
}
