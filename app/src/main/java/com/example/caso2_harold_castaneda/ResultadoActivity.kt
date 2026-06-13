package com.example.caso2_harold_castaneda

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity

class ResultadoActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        val txtResultado = findViewById<TextView>(R.id.txtResultado)
        val btnVolverFormulario = findViewById<Button>(R.id.btnVolverFormulario)
        val btnVolverMenuResultado = findViewById<Button>(R.id.btnVolverMenuResultado)

        val nombre = intent.getStringExtra("nombre")
        val apellido = intent.getStringExtra("apellido")
        val edad = intent.getStringExtra("edad")

        val mensaje = """
            Nombre: $nombre
            
            Apellido: $apellido
            
            Edad: $edad años
        """.trimIndent()

        txtResultado.text = mensaje

        btnVolverFormulario.setOnClickListener {
            finish()
        }

        btnVolverMenuResultado.setOnClickListener {
            val intent = Intent(this, MenuActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }
    }
}