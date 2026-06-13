package com.example.caso2_harold_castaneda

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity

class MenuActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val btnPaginaInstitucional = findViewById<Button>(R.id.btnPaginaInstitucional)
        val btnBuscarPaginas = findViewById<Button>(R.id.btnBuscarPaginas)
        val btnMensajes = findViewById<Button>(R.id.btnMensajes)

        btnPaginaInstitucional.setOnClickListener {
            val url = "https://www.umb.edu.co/"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }

        btnBuscarPaginas.setOnClickListener {
            val intent = Intent(this, BuscarActivity::class.java)
            startActivity(intent)
        }

        btnMensajes.setOnClickListener {
            val intent = Intent(this, FormularioActivity::class.java)
            startActivity(intent)
        }
    }
}