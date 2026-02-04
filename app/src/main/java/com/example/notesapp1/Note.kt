package com.example.notesapp1

data class Note(
    val id: Long,
    var title: String,
    var text: String,
    var category: String,
    val createdAt: Long
)
