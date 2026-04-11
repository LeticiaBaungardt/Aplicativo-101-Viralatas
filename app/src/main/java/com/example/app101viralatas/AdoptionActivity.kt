package com.example.app101viralatas

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.PopupMenu
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AdoptionActivity : AppCompatActivity() {

    lateinit var filterDogs: View
    lateinit var filterCats: View

    lateinit var recyclerPets: RecyclerView
    lateinit var adapter: PetAdapter

    var selectedType: String? = null
    var selectedSize: String = "all"

    //LISTA COMPLETA DE PETS
    val allPets = listOf(
        Pet("Buddy", R.drawable.adote_dog01, "dog", "large"),
        Pet("Bella", R.drawable.adote_cat01, "cat", "small"),
        Pet("Lunna", R.drawable.adote_dog02, "dog", "small"),
        Pet("Mia", R.drawable.adote_cat02, "cat", "medium"),
        Pet("Rocky", R.drawable.adote_cat03, "cat", "medium"),
        Pet("Nina", R.drawable.adote_cat04, "cat", "medium"),
        Pet("Amora", R.drawable.adote_dog03, "dog", "small"),
        Pet("Thor", R.drawable.adote_dog04, "dog", "large")
    )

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

        // FILTROS
        filterDogs = findViewById(R.id.filterDogs)
        filterCats = findViewById(R.id.filterCats)

        filterDogs.setBackgroundResource(R.drawable.bg_filter_unselected)
        filterCats.setBackgroundResource(R.drawable.bg_filter_unselected)

        selectedType = null

        // RECYCLER VIEW
        recyclerPets = findViewById(R.id.recyclerPets)


        recyclerPets.layoutManager = GridLayoutManager(this, 2)
        recyclerPets.adapter = adapter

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

    // FILTRO DOGS
    fun selectDogs(view: View) {
        if (selectedType == "dog") {
            selectedType = null
            filterDogs.setBackgroundResource(R.drawable.bg_filter_unselected)
        } else {
            selectedType = "dog"
            filterDogs.setBackgroundResource(R.drawable.bg_filter_selected)
            filterCats.setBackgroundResource(R.drawable.bg_filter_unselected)
        }

        applyFilters()
    }

    // FILTRO CATS
    fun selectCats(view: View) {
        if (selectedType == "cat") {
            selectedType = null
            filterCats.setBackgroundResource(R.drawable.bg_filter_unselected)
        } else {
            selectedType = "cat"
            filterCats.setBackgroundResource(R.drawable.bg_filter_selected)
            filterDogs.setBackgroundResource(R.drawable.bg_filter_unselected)
        }

        applyFilters()
    }

    // FILTRO TAMANHO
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

    // FILTRO PRINCIPAL
    fun applyFilters() {

        val filteredList = allPets.filter { pet ->

            val matchesType =
                selectedType == null || pet.type == selectedType

            val matchesSize =
                selectedSize == "all" || pet.size == selectedSize

            matchesType && matchesSize
        }

        adapter.updateList(filteredList)
    }

}