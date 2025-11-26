package com.example.minicalculadora

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout

class CheckBoxes : AppCompatActivity() {

    private lateinit var tilNum1: TextInputLayout
    private lateinit var tilNum2: TextInputLayout
    private lateinit var cbSumar: CheckBox
    private lateinit var cbRestar: CheckBox
    private lateinit var btnCalcular: Button
    private lateinit var tvResultado:TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_check_boxes)

        tilNum1 = findViewById(R.id.tilrbNum1)
        tilNum2 = findViewById(R.id.tilrbNum2)
        cbSumar = findViewById(R.id.rbSumar)
        cbRestar = findViewById(R.id.rbRestar)
        btnCalcular= findViewById(R.id.btnrbCalcular)
        tvResultado= findViewById(R.id.tvrbresultado)

        btnCalcular.setOnClickListener {
            realizarCalculo();

        }
    }

    private fun realizarCalculo() {
        val n1 = tilNum1.editText?.text.toString().toDouble()
        val n2 = tilNum2.editText?.text.toString().toDouble()

        val resultado = StringBuilder()

        if (cbSumar.isChecked){
            resultado.append("Suma = ${n1 + n2} \n")
        }
        if (cbRestar.isChecked){
            resultado.append("Resta = ${n1 - n2}\n")
        }

        tvResultado.text = resultado
    }
}