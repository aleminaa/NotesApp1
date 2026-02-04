package com.example.notesapp1

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AddEditNoteActivity : AppCompatActivity() {

    private var noteId: Long = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_note)

        val titleEditText = findViewById<EditText>(R.id.titleEditText)
        val categoryEditText = findViewById<EditText>(R.id.categoryEditText)
        val textEditText = findViewById<EditText>(R.id.textEditText)
        val saveButton = findViewById<Button>(R.id.saveButton)

        titleEditText.requestFocus()


        // Получаем данные (если это редактирование)
        noteId = intent.getLongExtra("id", -1)

        if (noteId != -1L) {
            titleEditText.setText(intent.getStringExtra("title"))
            categoryEditText.setText(intent.getStringExtra("category"))
            textEditText.setText(intent.getStringExtra("text"))
        }

        saveButton.setOnClickListener {
            val intent = intent
            intent.putExtra("id", noteId)
            intent.putExtra("title", titleEditText.text.toString())
            intent.putExtra("category", categoryEditText.text.toString())
            intent.putExtra("text", textEditText.text.toString())
            setResult(Activity.RESULT_OK, intent)
            finish()
        }
    }
}
