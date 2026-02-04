package com.example.notesapp1

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object NotesStorage {

    private const val PREFS_NAME = "notes_prefs"
    private const val NOTES_KEY = "notes_list"

    fun saveNotes(context: Context, notes: List<Note>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = Gson().toJson(notes)
        prefs.edit().putString(NOTES_KEY, json).apply()
    }

    fun loadNotes(context: Context): MutableList<Note> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(NOTES_KEY, null) ?: return mutableListOf()

        val type = object : TypeToken<MutableList<Note>>() {}.type
        return Gson().fromJson(json, type)
    }
}
