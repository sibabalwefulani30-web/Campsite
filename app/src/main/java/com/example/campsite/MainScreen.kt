package com.example.campsite

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_screen)

        val totalItems = findViewById<TextView>(R.id.TotalItems)
        val btnAddGears = findViewById<Button>(R.id.button2)

        // Update the display with the current count from MainActivity's companion object
        totalItems.text = "Total Items: ${MainActivity.gearlist.size}"

        val itemArray = ArrayList<String>()
        val quantityArray = ArrayList<String>()
        val categoryArray = ArrayList<String>()
        val commentsArray = ArrayList<String>()

        for (gear in MainActivity.gearlist) {
            itemArray.add(gear.item)
            quantityArray.add(gear.quantity.toString())
            categoryArray.add(gear.category)
            commentsArray.add(gear.comments)
        }

        // Navigation back to Add Gear screen (MainActivity)
        btnAddGears.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}