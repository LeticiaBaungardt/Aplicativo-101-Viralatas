package com.example.app101viralatas

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class VoluntaryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_voluntary)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.splash)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val titulo = findViewById<TextView>(R.id.titulo_header)
        titulo.text = "Voluntariado"


        val bottomNav = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.nav_voluntario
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

        val spinner = findViewById<Spinner>(R.id.spinnerAtividade)

        val opcoes = arrayOf(
            "Selecione uma atividade",
            "Banho",
            "Passeio",
            "Cuidados",
            "Veterinário"
        )

        val adapter = object : ArrayAdapter<String>(
            this,
            android.R.layout.simple_spinner_item,
            opcoes
        ) {

            override fun isEnabled(position: Int): Boolean {
                return position != 0
            }

            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                val view = super.getView(position, convertView, parent) as TextView

                if (position == 0) {
                    view.setTextColor(Color.parseColor("#6B7280")) // cinza claro
                } else {
                    view.setTextColor(Color.parseColor("#1D2939")) // texto normal
                }

                return view
            }

            override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
                val view = super.getDropDownView(position, convertView, parent) as TextView

                if (position == 0) {
                    view.setTextColor(Color.parseColor("#98A2B3"))
                } else {
                    view.setTextColor(Color.parseColor("#000000"))
                }

                return view
            }
        }

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
        spinner.setSelection(0)


    }
}