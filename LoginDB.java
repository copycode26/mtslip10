package com.example.practical;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class LoginDB extends SQLiteOpenHelper {

    public LoginDB(Context context) {
        super(context, "LoginDB", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE Login(username TEXT PRIMARY KEY, password TEXT)");

        // Insert sample user
        db.execSQL("INSERT INTO Login VALUES('admin','1234')");
        db.execSQL("INSERT INTO Login VALUES('mayur','1111')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS Login");
        onCreate(db);
    }

    public Cursor checkData(String username, String password) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor res = db.rawQuery(
                "SELECT * FROM Login WHERE username=? AND password=?",
                new String[]{username, password});

        return res;
    }
}