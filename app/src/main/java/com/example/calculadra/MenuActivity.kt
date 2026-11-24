package com.example.calculadra

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.imgIconoJuego)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnCalculadora = findViewById<Button>(R.id.btnCalculadora)
        val btnConvensor = findViewById<Button>(R.id.btnConversor)
        val btnJuego = findViewById<Button>(R.id.btnJuego)
        val btnLista = findViewById<Button>(R.id.btnLista)
        btnCalculadora.setOnClickListener {
            val intent = Intent(this, CalculadoraMetodos::class.java)
            startActivity(intent)
        }
        btnConvensor.setOnClickListener {
            val intent = Intent(this, ConversorActivity::class.java)
            startActivity(intent)
        }
        btnJuego.setOnClickListener {
            val intent = Intent(this, MinijuegoActivity::class.java)
            startActivity(intent)
        }
        btnLista.setOnClickListener {
            val intent = Intent (this, PCComponentes::class.java)
            startActivity(intent)
        }

    }
}