package com.example.campsite

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailedViewScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detailed_view_screen)
        Log.d("DetailedViewActivity", "Detailed view loaded")

        val txtGearlist: TextView = findViewById(R.id.txtGearlist)
        val btnBack: Button = findViewById(R.id.BacktoBase)

        // Build the full list using a loop - requirement: display full list with details
        val sb = StringBuilder()
        sb.append("Gear List Details\n\n")
        
        for (gear in MainActivity.gearlist) {
            sb.append("Item: ${gear.item}\n")
            sb.append("Category: ${gear.category}\n")
            sb.append("Quantity: ${gear.quantity}\n")
            sb.append("Comments: ${gear.comments}\n\n")
        }

        Log.d("DetailedView", "Displayed ${MainActivity.gearlist.size} gear items")

        //"Back to Base" button goes back to the main screen

        txtGearlist.text = if (sb.length <= 19) "No gear items found." else sb.toString()

        btnBack.setOnClickListener {
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}