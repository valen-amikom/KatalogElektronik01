package com.example.mynotes.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.mynotes.R
import com.example.mynotes.data.NoteData
import com.example.mynotes.model.Note

class AddNoteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etContent = findViewById<EditText>(R.id.etContent)
        val etPriority = findViewById<EditText>(R.id.etPriority)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val note = Note(
                etTitle.text.toString(),
                etContent.text.toString(),
                etPriority.text.toString()
            )
            NoteData.notes.add(note)
            finish()
        }
    }
}
