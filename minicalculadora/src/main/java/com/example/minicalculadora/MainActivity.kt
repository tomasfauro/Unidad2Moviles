package com.example.minicalculadora

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private lateinit var BtnBoxes: MaterialButton
    private lateinit var BtnRadio: MaterialButton
    private lateinit var BtnSpinner: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        BtnBoxes = findViewById(R.id.btnBoxes)
        BtnRadio = findViewById(R.id.btnRadio)
        BtnSpinner = findViewById(R.id.btnSpinner)

        BtnBoxes.setOnClickListener {
            Toast.makeText(this, "Pulsado CB", Toast.LENGTH_SHORT).show()
            Log.d("Mi app", "PulsadoCB")
            startActivity(Intent(this,CheckBoxes::class.java))
        }
        BtnRadio.setOnClickListener {
            Toast.makeText(this, "Pulsado RB", Toast.LENGTH_SHORT).show()
            Log.d("Mi app", "PulsadoRB")
            startActivity(Intent(this, RadioButtons::class.java))
        }
        BtnSpinner.setOnClickListener {
            Toast.makeText(this, "Pulsado Spinner", Toast.LENGTH_SHORT).show()
            Log.d("Mi app", "PulsadoSpinner")
            startActivity(Intent(this, Spinner::class.java))
        }

    }
}