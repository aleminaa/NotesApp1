package com.example.notesapp1

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class NoteDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_note_details)

        val titleTextView = findViewById<TextView>(R.id.detailTitle)
        val textTextView = findViewById<TextView>(R.id.detailText)
        val categoryTextView = findViewById<TextView>(R.id.detailCategory)

        // Получаем данные из Intent
        val title = intent.getStringExtra("title")
        val text = intent.getStringExtra("text")
        val category = intent.getStringExtra("category")

        titleTextView.text = title
        textTextView.text = text
        categoryTextView.text = category
    }
}
