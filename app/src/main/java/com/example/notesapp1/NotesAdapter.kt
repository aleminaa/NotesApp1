package com.example.notesapp1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class NoteAdapter(
    private val allNotes: MutableList<Note>
) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    private val filteredNotes = mutableListOf<Note>()

    init {
        filteredNotes.addAll(allNotes)
    }

    inner class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.noteTitle)
        val text: TextView = itemView.findViewById(R.id.noteContent)
        val category: TextView = itemView.findViewById(R.id.noteCategory)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_note, parent, false)
        return NoteViewHolder(view)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = filteredNotes[position]
        holder.title.text = note.title
        holder.text.text = note.text
        holder.category.text = note.category
    }

    override fun getItemCount(): Int = filteredNotes.size

    fun filter(query: String) {
        filteredNotes.clear()

        if (query.isBlank()) {
            filteredNotes.addAll(allNotes)
        } else {
            val lowerQuery = query.lowercase(Locale.getDefault())
            filteredNotes.addAll(
                allNotes.filter {
                    it.title.lowercase(Locale.getDefault()).contains(lowerQuery) ||
                            it.text.lowercase(Locale.getDefault()).contains(lowerQuery) ||
                            it.category.lowercase(Locale.getDefault()).contains(lowerQuery)
                }
            )
        }

        notifyDataSetChanged()
    }
}
