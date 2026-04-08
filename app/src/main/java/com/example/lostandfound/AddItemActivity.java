package com.example.lostandfound;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lostandfound.DatabaseHelper;

public class AddItemActivity extends AppCompatActivity {

    Spinner type;
    DatabaseHelper db;
    EditText name, place, date, time, contact;

    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_add);

        name = findViewById(R.id.name);
        contact = findViewById(R.id.contact);
        type = findViewById(R.id.type);
        place = findViewById(R.id.place);
        date = findViewById(R.id.date);
        time = findViewById(R.id.time);

        db = new DatabaseHelper(this);

        String[] types = {"Lost", "Found"};
        type.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, types));
    }

    public void save(View v){
        db.insert(
                name.getText().toString(),
                type.getSelectedItem().toString(),
                place.getText().toString(),
                date.getText().toString(),
                time.getText().toString(),
                contact.getText().toString()
        );

        Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show();
    }
}