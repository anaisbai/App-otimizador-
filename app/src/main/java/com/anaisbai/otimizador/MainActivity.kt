package com.anaisbai.otimizador

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import kotlin.concurrent.thread

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val status = TextView(this).apply {
            text = "Precisa de root"
            gravity = Gravity.CENTER
        }
        fun botao(titulo: String, ligar: Boolean) = Button(this).apply {
            text = titulo
            setOnClickListener {
                status.text = "Aguarde..."
                thread {
                    val ok = tela90(ligar)
                    runOnUiThread {
                        status.text = if (ok) "Comando executado. Confira a tela." else "Falhou: root negado ou ausente."
                    }
                }
            }
        }
        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(48, 48, 48, 48)
            addView(botao("Ativar 90 Hz", true))
            addView(botao("Voltar ao normal", false))
            addView(status)
        })
    }

    private fun tela90(ligar: Boolean): Boolean = try {
        val cmd = if (ligar)
            "settings put system min_refresh_rate 90.0 && settings put system peak_refresh_rate 90.0"
        else
            "settings delete system min_refresh_rate && settings delete system peak_refresh_rate"
        ProcessBuilder("su", "-c", cmd).start().waitFor() == 0
    } catch (e: Exception) {
        false
    }
}
