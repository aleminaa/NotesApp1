package com.example.notesapp1

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AddNoteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        val titleEditText = findViewById<EditText>(R.id.titleEditText)
        val textEditText = findViewById<EditText>(R.id.textEditText)
        val categoryEditText = findViewById<EditText>(R.id.categoryEditText)
        val saveButton = findViewById<Button>(R.id.saveNoteButton)

        saveButton.setOnClickListener {
            val title = titleEditText.text.toString()
            val text = textEditText.text.toString()
            val category = categoryEditText.text.toString()

            if (title.isNotBlank() && text.isNotBlank()) {
                intent.putExtra("title", title)
                intent.putExtra("text", text)
                intent.putExtra("category", category)
                setResult(Activity.RESULT_OK, intent)
                finish()
            }
        }
    }
}
