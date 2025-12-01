package com.example.post7_060

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnViewBooks: Button = findViewById(R.id.btnViewBooks)
        val btnViewDetail: Button = findViewById(R.id.btnViewDetail)

        btnViewBooks.setOnClickListener {
            startActivity(Intent(this, Book::class.java))
        }

        btnViewDetail.setOnClickListener {
            val intent = Intent(this, Book::class.java)
            intent.putExtra("BOOK_ID", 1)
        }
    }
}