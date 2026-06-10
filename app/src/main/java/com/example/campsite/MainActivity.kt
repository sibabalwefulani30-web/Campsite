package com.example.campsite

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

data class Gear(val item: String, val category: String, val quantity: Int, val comments: String)

class MainActivity : AppCompatActivity() {

    companion object {
        val gearlist = mutableListOf<Gear>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtItemname = findViewById<EditText>(R.id.edtItemname)
        val edtCategory = findViewById<EditText>(R.id.edtCategory)
        val edtQuantity = findViewById<EditText>(R.id.edtQuantity)
        val edtComments = findViewById<EditText>(R.id.edtComments)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSecond = findViewById<Button>(R.id.btnSecond)
        val btnExit = findViewById<Button>(R.id.btnExit)

        btnAdd.setOnClickListener {
            val item = edtItemname.text.toString()
            val category = edtCategory.text.toString()
            val quantityStr = edtQuantity.text.toString()
            val comments = edtComments.text.toString()

            if (item.isNotEmpty() && category.isNotEmpty() && quantityStr.isNotEmpty()) {
                try {
                    val quantity = quantityStr.toInt()
                    val gear = Gear(item, category, quantity, comments)
                    gearlist.add(gear)
                    Toast.makeText(this, "Gear added successfully", Toast.LENGTH_SHORT).show()

                    // Clear fields
                    edtItemname.text.clear()
                    edtCategory.text.clear()
                    edtQuantity.text.clear()
                    edtComments.text.clear()
                } catch (e: NumberFormatException) {
                    Toast.makeText(this, "Please enter a valid quantity", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT).show()
            }
        }

        btnSecond.setOnClickListener {
            val intent = Intent(this, MainScreen::class.java)
            startActivity(intent)
        }

        btnExit.setOnClickListener {
            finish()
        }
    }
}