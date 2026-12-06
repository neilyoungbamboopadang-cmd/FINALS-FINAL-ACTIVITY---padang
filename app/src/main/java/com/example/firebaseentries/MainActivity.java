package com.example.firebaseentries;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText etField1, etField2;
    private Button btnSubmit, btnView;
    private ListView listView;

    private DatabaseReference entriesRef;
    private ArrayAdapter<String> adapter;
    private final List<String> rows = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etField1 = findViewById(R.id.etField1);
        etField2 = findViewById(R.id.etField2);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnView = findViewById(R.id.btnView);
        listView = findViewById(R.id.listView);

        // If your database is NOT in us-central1, use:
        // FirebaseDatabase.getInstance("https://YOUR-PROJECT-default-rtdb.<region>.firebasedatabase.app")
        entriesRef = FirebaseDatabase.getInstance().getReference("entries");

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, rows);
        listView.setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> saveEntry());
        btnView.setOnClickListener(v -> loadEntries());
    }

    private void saveEntry() {
        String value1 = etField1.getText().toString().trim();
        String value2 = etField2.getText().toString().trim();

        // Validation: neither field may be empty
        if (value1.isEmpty() || value2.isEmpty()) {
            Toast.makeText(this, "Please fill in both fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // push() creates a unique key for each new record
        String key = entriesRef.push().getKey();
        if (key == null) {
            Toast.makeText(this, "Failed to save record", Toast.LENGTH_SHORT).show();
            return;
        }

        entriesRef.child(key).setValue(new Entry(value1, value2))
                .addOnSuccessListener(unused -> {
                    etField1.setText("");
                    etField2.setText("");
                    etField1.requestFocus();
                    Toast.makeText(this, "Record saved successfully", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Save failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }

    private void loadEntries() {
        entriesRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                rows.clear();
                for (DataSnapshot child : snapshot.getChildren()) {
                    Entry entry = child.getValue(Entry.class);
                    if (entry != null) {
                        rows.add(entry.field1 + "\n" + entry.field2);
                    }
                }
                adapter.notifyDataSetChanged();

                if (rows.isEmpty()) {
                    Toast.makeText(MainActivity.this, "No records found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(MainActivity.this,
                        "Failed to load records: " + error.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
