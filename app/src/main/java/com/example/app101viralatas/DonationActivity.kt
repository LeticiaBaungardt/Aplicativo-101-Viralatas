package com.example.app101viralatas

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DonationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_donation)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.splash)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val titulo = findViewById<TextView>(R.id.titulo_header)
        titulo.text = "Doação"


        val bottomNav = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.nav_doacao
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    finish()
                    true
                }

                R.id.nav_doacao -> {
                    startActivity(Intent(this, DonationActivity::class.java))
                    finish()
                    true
                }

                R.id.nav_adote -> {
                    startActivity(Intent(this, AdoptionActivity::class.java))
                    finish()
                    true
                }

                R.id.nav_voluntario -> {
                    startActivity(Intent(this, VoluntaryActivity::class.java))
                    finish()
                    true
                }

                R.id.nav_sobre -> {
                    startActivity(Intent(this, AboutUsActivity::class.java))
                    finish()
                    true
                }

                else -> false
            }
        }


//        botoes da tela

        val vakinha = findViewById<LinearLayout>(R.id.cardVakinha)

        vakinha.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.vakinha.com.br/vaquinha/clinica-veterinaria-101-viralatas")
            )
            startActivity(intent)
        }

        val rifas = findViewById<LinearLayout>(R.id.cardRifas)
        rifas.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://l.instagram.com/?u=https%3A%2F%2Fapi.whatsapp.com%2Fsend%2F%3Fphone%3D5551991251609%26utm_source%3Dig%26utm_medium%3Dsocial%26utm_content%3Dlink_in_bio%26fbclid%3DPAZXh0bgNhZW0CMTEAc3J0YwZhcHBfaWQMMjU2MjgxMDQwNTU4AAGnQSRKVXuimtHDX2UqVe_GZ63mtwVGW6fDEM104t_tDuPFPcYjA6kMdEuJYjY_aem_8fbJ10momwmocXjv5zS68g&e=AT7jnwRQnnY6Zo12LlxoKxTHp_7jNYQSeN--VEykOWlx750F1dNTqUXLv1YjMKxb5mmuYFVA8XwZK2Yj_maoWAyo54M9GoWvfqTocPtCkg")
            )
            startActivity(intent)
        }

        val apadrinhar = findViewById<LinearLayout>(R.id.cardApadrinhar)
        apadrinhar.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://apoia.se/euapoio101viralatas")
            )
            startActivity(intent)
        }

        val loja = findViewById<LinearLayout>(R.id.cardLoja)
        loja.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.instagram.com/brecho101viralatas/")
            )
            startActivity(intent)
        }

        val pix = findViewById<LinearLayout>(R.id.cardPix)
        pix.setOnClickListener {

            val chavePix = "seu-pix@exemplo.com"

            val clipboard = getSystemService(CLIPBOARD_SERVICE) as android.content.ClipboardManager
            val clip = android.content.ClipData.newPlainText("PIX", chavePix)
            clipboard.setPrimaryClip(clip)

            Toast.makeText(this, "Chave PIX copiada!", Toast.LENGTH_SHORT).show()
        }


    }
}