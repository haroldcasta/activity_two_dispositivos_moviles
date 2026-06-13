package com.example.caso2_harold_castaneda

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity

class BuscarActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_buscar)

        val edtUrl = findViewById<EditText>(R.id.edtUrl)
        val btnAbrirUrl = findViewById<Button>(R.id.btnAbrirUrl)
        val btnVolverMenu = findViewById<Button>(R.id.btnVolverMenu)

        btnAbrirUrl.setOnClickListener {
            var url = edtUrl.text.toString().trim()

            if (url.isEmpty()) {
                Toast.makeText(this, "Ingrese una URL", Toast.LENGTH_SHORT).show()
            } else {
                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    url = "https://$url"
                }

                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                startActivity(intent)
            }
        }

        btnVolverMenu.setOnClickListener {
            finish()
        }
    }
}