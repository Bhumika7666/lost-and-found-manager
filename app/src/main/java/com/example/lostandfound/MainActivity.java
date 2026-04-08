package com.example.lostandfound;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public void addItem(View v){
        startActivity(new Intent(this, AddItemActivity.class));
    }

    public void viewItems(View v){
        startActivity(new Intent(this, com.example.lostandfound.ViewItemsActivity.class));
    }

    protected void onCreate(Bundle b){
        super.onCreate(b);
        setContentView(R.layout.activity_main);
    }
}