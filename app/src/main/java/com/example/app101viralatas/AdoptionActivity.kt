package com.example.app101viralatas

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AdoptionActivity : AppCompatActivity() {

    lateinit var filterDogs: View
    lateinit var filterCats: View

    var selectedType: String? = null
    var selectedSize: String = "all"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_adoption)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.splash)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val titulo = findViewById<TextView>(R.id.titulo_header)
        titulo.text = "Adoção"

        // REFERÊNCIAS DOS FILTROS
        filterDogs = findViewById(R.id.filterDogs)
        filterCats = findViewById(R.id.filterCats)

        filterDogs.setBackgroundResource(R.drawable.bg_filter_unselected)
        filterCats.setBackgroundResource(R.drawable.bg_filter_unselected)

        selectedType = null

        // BOTTOM NAV
        val bottomNav = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.nav_adote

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
                R.id.nav_adote -> true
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
    }


    fun selectDogs(view: View) {
        if (selectedType == "dog") {
            // desmarcar
            selectedType = null
            filterDogs.setBackgroundResource(R.drawable.bg_filter_unselected)
        } else {
            selectedType = "dog"
            filterDogs.setBackgroundResource(R.drawable.bg_filter_selected)
            filterCats.setBackgroundResource(R.drawable.bg_filter_unselected)
        }

        applyFilters()
    }

    fun selectCats(view: View) {
        if (selectedType == "cat") {
            selectedType = null
            filterCats.setBackgroundResource(R.drawable.bg_filter_unselected)
        } else {
            selectedType = "cat"
            filterCats.setBackgroundResource(R.drawable.bg_filter_unselected)
            filterDogs.setBackgroundResource(R.drawable.bg_filter_unselected)
            filterCats.setBackgroundResource(R.drawable.bg_filter_selected)
        }

        applyFilters()
    }

    fun openSizeMenu(view: View) {
        val popup = PopupMenu(this, view)

        popup.menu.add("Todos")
        popup.menu.add("Pequeno")
        popup.menu.add("Médio")
        popup.menu.add("Grande")

        popup.setOnMenuItemClickListener {
            selectedSize = when (it.title.toString()) {
                "Pequeno" -> "small"
                "Médio" -> "medium"
                "Grande" -> "large"
                else -> "all"
            }

            applyFilters()
            true
        }

        popup.show()
    }

    fun applyFilters() {
        val grid = findViewById<GridLayout>(R.id.gridPets)

        for (i in 0 until grid.childCount) {
            val card = grid.getChildAt(i)
            val tag = card.tag.toString() // ex: "dog_medium"

            val matchesType =
                selectedType == null || tag.contains(selectedType!!)

            val matchesSize =
                selectedSize == "all" || tag.contains(selectedSize)

            if (matchesType && matchesSize) {
                card.visibility = View.VISIBLE
            } else {
                card.visibility = View.GONE
            }
        }

        grid.requestLayout()
    }

    fun openPetDetail(view: View) {
        val intent = Intent(this, PetProfileActivity::class.java)
        startActivity(intent)
    }


}