package com.example.lostandfound;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context context) {
        super(context, "LostFoundDB", null, 1);
    }

   public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE items(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT," +
                "type TEXT," +
                "place TEXT," +
                "date TEXT," +
                "time TEXT," +
                "contact TEXT)");
    }

    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {}

    public void insert(String name, String type, String place, String date, String time, String contact) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("name", name);
        cv.put("type", type);
        cv.put("place", place);
        cv.put("date", date);
        cv.put("time", time);
        cv.put("contact", contact);

        db.insert("items", null, cv);
    }

    public Cursor getAll() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM items", null);
    }
}