package com.example.farmaciaemcasa

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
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
        val edtEmail = findViewById<EditText>(R.id.edtEmailRecuperacao)
        val btnEnviarCodigo = findViewById<TextView>(R.id.btnEnviarCodigo)
        val layoutCodigoContainer = findViewById<LinearLayout>(R.id.layoutCodigoContainer)
        val btnConfirmarCodigo = findViewById<TextView>(R.id.btnConfirmarCodigo)
        val txtVoltarLogin = findViewById<TextView>(R.id.txtVoltarLogin)

        btnBack?.setOnClickListener {
            finish()
        }

        btnEnviarCodigo?.setOnClickListener {
            val email = edtEmail?.text.toString().trim()
            if (email.isEmpty()) {
                Toast.makeText(this, R.string.code_empty_email, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            AlertDialog.Builder(this)
                .setTitle(R.string.code_popup_title)
                .setMessage(R.string.code_popup_msg)
                .setPositiveButton(R.string.btn_ok) { dialog, _ ->
                    dialog.dismiss()
                }
                .show()

            layoutCodigoContainer?.visibility = View.VISIBLE
        }

        btnConfirmarCodigo?.setOnClickListener {
            Toast.makeText(this, R.string.code_success_msg, Toast.LENGTH_LONG).show()
            finish()
        }

        txtVoltarLogin?.setOnClickListener {
            finish()
        }
    }
}
