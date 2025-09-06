package com.example.roteiro3

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val button: Button = findViewById(R.id.buttonClique)
        val editNome: EditText = findViewById(R.id.editNome)
        val txtSaida: TextView = findViewById(R.id.txtSaida)
        val img: ImageView = findViewById(R.id.minhaImagem)

        button.setOnClickListener {
            val nome: String = editNome.text.toString().trim()

            if (nome.isNotEmpty()) {
                txtSaida.text = "Olá, $nome!"
                img.setImageResource(R.drawable.avatar2)
                img.visibility = View.VISIBLE
            } else {
                txtSaida.text = "Digite seu nome primeiro!"
                img.visibility = View.GONE
            }
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}