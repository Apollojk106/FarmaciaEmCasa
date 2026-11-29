package com.example.farmaciaemcasa

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RecuperarSenha : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recuperar_senha)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnEnviarRecuperacao = findViewById<TextView>(R.id.btnEnviarRecuperacao)
        val txtVoltarLogin = findViewById<TextView>(R.id.txtVoltarLogin)

        btnBack?.setOnClickListener {
            finish()
        }

        btnEnviarRecuperacao?.setOnClickListener {
            Toast.makeText(this, R.string.recovery_sent_msg, Toast.LENGTH_SHORT).show()
            finish()
        }

        txtVoltarLogin?.setOnClickListener {
            finish()
        }
    }
}
