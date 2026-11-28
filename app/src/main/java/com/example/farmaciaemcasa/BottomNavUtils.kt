package com.example.farmaciaemcasa

import android.app.Activity
import android.content.Intent
import android.widget.ImageView

@Suppress("DEPRECATION")
fun Activity.setupBottomNavigation() {
    val btnHome = findViewById<ImageView>(R.id.btnNavHome)
    val btnNotificacoes = findViewById<ImageView>(R.id.btnNavNotificacoes)
    val btnPedidos = findViewById<ImageView>(R.id.btnNavPedidos)
    val btnPerfil = findViewById<ImageView>(R.id.btnNavPerfil)

    val activeAlpha = 1.0f
    val inactiveAlpha = 0.55f

    btnHome?.alpha = if (this is Menu) activeAlpha else inactiveAlpha
    btnNotificacoes?.alpha = if (this is Notificacoes) activeAlpha else inactiveAlpha
    btnPedidos?.alpha = if (this is Pedido) activeAlpha else inactiveAlpha
    btnPerfil?.alpha = if (this is Perfil) activeAlpha else inactiveAlpha

    btnHome?.setOnClickListener {
        if (this !is Menu) {
            val intent = Intent(this, Menu::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
            overridePendingTransition(0, 0)
        }
    }

    btnNotificacoes?.setOnClickListener {
        if (this !is Notificacoes) {
            val intent = Intent(this, Notificacoes::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
            overridePendingTransition(0, 0)
        }
    }

    btnPedidos?.setOnClickListener {
        if (this !is Pedido) {
            val intent = Intent(this, Pedido::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
            overridePendingTransition(0, 0)
        }
    }

    btnPerfil?.setOnClickListener {
        if (this !is Perfil) {
            val intent = Intent(this, Perfil::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
            startActivity(intent)
            overridePendingTransition(0, 0)
        }
    }
}
