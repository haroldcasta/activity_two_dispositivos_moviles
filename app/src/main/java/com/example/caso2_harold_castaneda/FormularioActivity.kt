package com.example.caso2_harold_castaneda

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity

class FormularioActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulario)

        val edtNombre = findViewById<EditText>(R.id.edtNombre)
        val edtApellido = findViewById<EditText>(R.id.edtApellido)
        val edtEdad = findViewById<EditText>(R.id.edtEdad)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)
        val btnVolverMenuFormulario = findViewById<Button>(R.id.btnVolverMenuFormulario)

        btnRegistrar.setOnClickListener {
            val nombre = edtNombre.text.toString().trim()
            val apellido = edtApellido.text.toString().trim()
            val edad = edtEdad.text.toString().trim()

            if (nombre.isEmpty() || apellido.isEmpty() || edad.isEmpty()) {
                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, ResultadoActivity::class.java)
                intent.putExtra("nombre", nombre)
                intent.putExtra("apellido", apellido)
                intent.putExtra("edad", edad)
                startActivity(intent)
            }
        }

        btnVolverMenuFormulario.setOnClickListener {
            finish()
        }
    }
}