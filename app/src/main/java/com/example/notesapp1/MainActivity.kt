package com.example.notesapp1

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var notesRecyclerView: RecyclerView
    private lateinit var addNoteButton: Button
    private lateinit var searchEditText: EditText

    private lateinit var notesList: MutableList<Note>
    private lateinit var adapter: NoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Загружаем сохранённые заметки
        notesList = NotesStorage.loadNotes(this)

        // UI
        notesRecyclerView = findViewById(R.id.notesRecyclerView)
        addNoteButton = findViewById(R.id.addNoteButton)
        searchEditText = findViewById(R.id.searchEditText)

        // RecyclerView
        adapter = NoteAdapter(notesList)
        notesRecyclerView.layoutManager = LinearLayoutManager(this)
        notesRecyclerView.adapter = adapter

        // Кнопка добавления заметки
        addNoteButton.setOnClickListener {
            val intent = Intent(this, AddNoteActivity::class.java)
            startActivityForResult(intent, ADD_NOTE_REQUEST)
        }

        // Поиск
        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                adapter.filter(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        // Показать все заметки при старте
        adapter.filter("")
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == ADD_NOTE_REQUEST && resultCode == Activity.RESULT_OK && data != null) {

            val title = data.getStringExtra("title") ?: return
            val text = data.getStringExtra("text") ?: return
            val category = data.getStringExtra("category") ?: ""

            val note = Note(
                id = System.currentTimeMillis(),
                title = title,
                text = text,
                category = category,
                createdAt = System.currentTimeMillis()
            )

            notesList.add(0, note)
            NotesStorage.saveNotes(this, notesList)

            adapter.filter(searchEditText.text.toString())
            notesRecyclerView.scrollToPosition(0)
        }
    }

    override fun onPause() {
        super.onPause()
        NotesStorage.saveNotes(this, notesList)
    }

    companion object {
        private const val ADD_NOTE_REQUEST = 1
    }
}
