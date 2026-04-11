package com.example.app101viralatas

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AboutUsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about_us)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.splash)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val titulo = findViewById<TextView>(R.id.titulo_header)
        titulo.text = "Sobre Nós"


        val bottomNav = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.nav_sobre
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

        val insta = findViewById<ImageView>(R.id.instagram)
        val face = findViewById<ImageView>(R.id.facebook)
        val whats = findViewById<ImageView>(R.id.whatsapp)

        insta.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/101viralatas"))
            startActivity(intent)
        }

        face.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/ONG101viralatas/"))
            startActivity(intent)
        }

        whats.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/5551991251609"))
            startActivity(intent)
        }


    }
}