package com.example.icetask1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        val itemArray = ArrayList<String>()
        val categoryArray = ArrayList<String>()
        val quantityArray = ArrayList<Int>()
        val commentArray = ArrayList<String>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtItem = findViewById<EditText>(R.id.edtItem)
        val edtCategory = findViewById<EditText>(R.id.edtCategory)
        val edtQuantity = findViewById<EditText>(R.id.edtQuantity)
        val edtComment = findViewById<EditText>(R.id.edtComment)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnNext = findViewById<Button>(R.id.btnNext)
        val btnExit = findViewById<Button>(R.id.btnExit)

        btnAdd.setOnClickListener {

            val item = edtItem.text.toString()
            val category = edtCategory.text.toString()
            val quantityText = edtQuantity.text.toString()
            val comment = edtComment.text.toString()

            if (item.isEmpty() ||
                category.isEmpty() ||
                quantityText.isEmpty() ||
                comment.isEmpty()) {

                Toast.makeText(this,
                    "Please fill in all fields",
                    Toast.LENGTH_SHORT).show()

            } else {

                val quantity = quantityText.toInt()

                itemArray.add(item)
                categoryArray.add(category)
                quantityArray.add(quantity)
                commentArray.add(comment)

                Toast.makeText(this,
                    "Item Added",
                    Toast.LENGTH_SHORT).show()

                edtItem.text.clear()
                edtCategory.text.clear()
                edtQuantity.text.clear()
                edtComment.text.clear()
            }
        }

        btnNext.setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }

        btnExit.setOnClickListener {
            finish()
        }
    }
}
