package com.example.demoabriractivity

import android.content.Intent
import android.location.Address
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout
import java.util.regex.Pattern

class MainActivity : AppCompatActivity() {

    private lateinit var tilUsername: TextInputLayout
    private lateinit var tilEmail: TextInputLayout
    private lateinit var btnAceptar: Button
    private lateinit var tilTelefono: TextInputLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnAceptar = findViewById(R.id.btnaceptar)
        tilEmail = findViewById(R.id.tilEmail)
        tilUsername= findViewById(R.id.tilUsername)
        tilTelefono=findViewById(R.id.tilTelefono)

        //asignamos acción al botón ACEPTAR
        configurarBotonAceptar()
    }

    private fun configurarBotonAceptar() {
        btnAceptar.setOnClickListener {
            val exito = validarCampos(tilUsername, tilEmail)

            if (exito) {
                Toast.makeText(this, "OK", Toast.LENGTH_SHORT).show()
//                val intent = Intent(this, SegundaActivity::class.java)
//                intent.putExtra("USERNAME", tilUsername.editText?.text?.toString()?.trim()?: "")
//                intent.putExtra("EMAIL", tilEmail.editText?.text?.toString()?.trim()?: "")
//                intent.putExtra("TELEFONO", tilTelefono.editText?.text?.toString()?.trim()?: "")
//
                //opcion con apply
//                val intent = Intent(this, SegundaActivity::class.java).apply {
//                putExtra(
//                    "USERNAME",
//                    tilUsername.editText?.text?.toString()?.trim() ?: "")
//                putExtra(
//                    "EMAIL",
//                    tilEmail.editText?.text?.toString()?.trim() ?: "")
//                putExtra(
//                    "TELEFONO",
//                    tilTelefono.editText?.text?.toString()?.trim() ?: "")
//                }

                val usuario = Usuario(
                    username = tilUsername.editText?.text?.toString()?.trim()?: "",
                    telefono = tilTelefono.editText?.text?.toString()?.trim() ?: "",
                    email = tilEmail.editText?.text?.toString()?.trim() ?: ""
                )

                val intent = Intent(this, SegundaActivity::class.java)
                intent.putExtra("OBJETO_USUARIO", usuario)
                startActivity(intent)
            } else {
                Toast.makeText(this, "NOK", Toast.LENGTH_SHORT).show()
            }

        }
    }

    private fun validarCampos(
        tilUsername: TextInputLayout,
        tilEmail: TextInputLayout
    ): Boolean {
        val usernameValido = validarUsername(tilUsername)
        val emailValido = validarEmail(tilEmail)

        return usernameValido && emailValido
    }

    private fun validarEmail(tilEmail: TextInputLayout): Boolean {
        val email = tilEmail.editText?.text?.toString()?.trim() ?: ""

        return when {
            email.isEmpty() -> {
                tilEmail.error = "El email no puede estar vacío"
                false
            }
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                tilEmail.error = "No es un email valido"
                false
            }

            else -> {
                tilEmail.error = null
                true
            }
        }
    }

    private fun validarUsername(tilUsername: TextInputLayout): Boolean {
        val username = tilUsername.editText?.text?.toString()?.trim() ?: ""

        return when {
            username.isEmpty() -> {
                tilUsername.error = "El usuario no puede estar vacío"
                false
            }
            username.length > 10 ->{ //No es necesario. Solo para ver como se haria por código
                tilUsername.error = "longitud deber ser < 10"
                false
            }
            else -> {
                tilUsername.error = null
                true
            }
        }
    }


    fun manejarClickCancelar(view: View) {
         Toast.makeText(this, "Has pulsado Cancelar", Toast.LENGTH_LONG).show()
     }
}