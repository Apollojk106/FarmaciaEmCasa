package com.example.farmaciaemcasa

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtUser = findViewById<EditText>(R.id.edtUser)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnEntrar = findViewById<TextView>(R.id.btnEntrar)
        val txtEsqueceuSenha = findViewById<TextView>(R.id.txtEsqueceuSenha)
        val txtCadastreSe = findViewById<TextView>(R.id.txtCadastreSe)

        btnEntrar?.setOnClickListener {
            val user = edtUser?.text.toString().trim()
            val password = edtPassword?.text.toString().trim()

            if ((user == "Cliente") && (password == "1234")) {
                val intent = Intent(this, Menu::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, R.string.login_invalid_credentials, Toast.LENGTH_SHORT).show()
            }
        }

        txtEsqueceuSenha?.setOnClickListener {
            startActivity(Intent(this, RecuperarSenha::class.java))
        }

        txtCadastreSe?.setOnClickListener {
            startActivity(Intent(this, Cadastro::class.java))
        }
    }
}
