package com.example.app101viralatas

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView


class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.splash)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recycler = findViewById<RecyclerView>(R.id.recyclerFeed)
        recycler.layoutManager = GridLayoutManager(this, 3)
        recycler.setHasFixedSize(true)

        val imagens = listOf(
            R.drawable.feed_insta_01,
            R.drawable.feed_insta_02,
            R.drawable.feed_insta_03,
            R.drawable.feed_insta_04,
            R.drawable.feed_insta_05,
            R.drawable.feed_insta_06
        )

        val links = listOf(
            "https://www.instagram.com/p/DUDob_ojdae/",
            "https://www.instagram.com/p/DUEF7XBkWea/",
            "https://www.instagram.com/p/DUEb3Y0EWqq/",
            "https://www.instagram.com/p/DWHx9P6Fv9o/?img_index=1",
            "https://www.instagram.com/p/DV9M_26jOTw/",
            "https://www.instagram.com/p/DV8tTygjdOl/"
        )

        recycler.adapter = FeedAdapter(this, imagens, links)
        val btn = findViewById<TextView>(R.id.btnInstagram)

        btn.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.instagram.com/101viralatas/")
            )
            startActivity(intent)
        }


        val bottomNav = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottomNav)

        bottomNav.selectedItemId = R.id.nav_home

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true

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



    }
}