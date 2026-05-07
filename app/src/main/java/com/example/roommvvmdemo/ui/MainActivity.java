package com.example.roommvvmdemo.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.roommvvmdemo.R;
import com.example.roommvvmdemo.data.local.Note;
import com.example.roommvvmdemo.viewmodel.NoteViewModel;

public class MainActivity extends AppCompatActivity {

    private NoteViewModel noteViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etTitle = findViewById(R.id.etTitle);
        EditText etDescription = findViewById(R.id.etDescription);

        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnDeleteAll = findViewById(R.id.btnDeleteAll);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        recyclerView.setHasFixedSize(true);

        NoteAdapter adapter = new NoteAdapter();

        recyclerView.setAdapter(adapter);

        noteViewModel = new ViewModelProvider(this)
                .get(NoteViewModel.class);

        noteViewModel.getAllNotes()
                .observe(this, notes -> {
                    adapter.setNotes(notes);
                });

        btnAdd.setOnClickListener(v -> {

            String title = etTitle.getText().toString();
            String description =
                    etDescription.getText().toString();

            if (title.isEmpty() || description.isEmpty()) {

                Toast.makeText(
                        this,
                        "Remplir tous les champs",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            Note note = new Note(title, description);

            noteViewModel.insert(note);

            etTitle.setText("");
            etDescription.setText("");
        });

        btnDeleteAll.setOnClickListener(v -> {
            noteViewModel.deleteAllNotes();
        });
    }
}