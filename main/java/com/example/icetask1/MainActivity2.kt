package com.example.icetask1

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val txtDisplay = findViewById<TextView>(R.id.txtDisplay)

        val btnDisplay = findViewById<Button>(R.id.btnDisplay)
        val btnQuantity = findViewById<Button>(R.id.btnQuantity)
        val btnBack = findViewById<Button>(R.id.btnBack)

        btnDisplay.setOnClickListener {

            var output = ""

            for (i in MainActivity.itemArray.indices) {

                output +=
                    "Item: ${MainActivity.itemArray[i]}\n" +
                            "Category: ${MainActivity.categoryArray[i]}\n" +
                            "Quantity: ${MainActivity.quantityArray[i]}\n" +
                            "Comment: ${MainActivity.commentArray[i]}\n\n"
            }

            txtDisplay.text = output
        }

        btnQuantity.setOnClickListener {

            var output = ""

            for (i in MainActivity.quantityArray.indices) {

                if (MainActivity.quantityArray[i] >= 2) {

                    output +=
                        "${MainActivity.itemArray[i]} - Quantity: ${MainActivity.quantityArray[i]}\n"
                }
            }

            txtDisplay.text = output
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}
