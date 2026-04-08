package com.example.lostandfound;

import android.database.Cursor;
import android.os.Bundle;
import android.text.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lostandfound.DatabaseHelper;

import java.util.*;

public class ViewItemsActivity extends AppCompatActivity {

    ListView listView;
    EditText search;
    ArrayList<String> list = new ArrayList<>();
    ArrayAdapter adapter;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_view);

        listView = findViewById(R.id.listView);
        search = findViewById(R.id.search);

        db = new DatabaseHelper(this);

        loadData(); // ✅ THIS CALLS THE METHOD

        adapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1, list);
        listView.setAdapter(adapter);

        // SEARCH
        search.addTextChangedListener(new TextWatcher() {
            public void afterTextChanged(Editable s) {
                filter(s.toString());
            }
            public void beforeTextChanged(CharSequence c, int a, int b, int d) {}
            public void onTextChanged(CharSequence c, int a, int b, int d) {}
        });

        // CONTACT OWNER
        listView.setOnItemClickListener((a, v, i, l) -> {
            Toast.makeText(this, list.get(i), Toast.LENGTH_LONG).show();
        });
    }

    // ✅ THIS IS loadData()
    void loadData(){
        Cursor c = db.getAll();
        list.clear();

        while(c.moveToNext()){

            String name = c.getString(c.getColumnIndexOrThrow("name"));
            String type = c.getString(c.getColumnIndexOrThrow("type"));
            String place = c.getString(c.getColumnIndexOrThrow("place"));
            String date = c.getString(c.getColumnIndexOrThrow("date"));
            String time = c.getString(c.getColumnIndexOrThrow("time"));
            String contact = c.getString(c.getColumnIndexOrThrow("contact"));

            String item =
                    "Name: " + name +
                            "\nType: " + type +
                            "\nPlace: " + place +
                            "\nDate: " + date +
                            "\nTime: " + time +
                            "\nContact: " + contact;

            list.add(item);
        }
    }

    // FILTER METHOD
    void filter(String text){
        ArrayList<String> temp = new ArrayList<>();
        for(String s : list){
            if(s.toLowerCase().contains(text.toLowerCase())){
                temp.add(s);
            }
        }
        adapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1, temp);
        listView.setAdapter(adapter);
    }
}