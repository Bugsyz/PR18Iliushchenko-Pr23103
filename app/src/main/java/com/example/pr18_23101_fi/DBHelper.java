package com.example.pr18_23101_fi;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DBHelper extends SQLiteOpenHelper {
    private static final String LOG_TAG = "myLogs";

    public DBHelper(Context context) {
        super(context, "myDB", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        Log.d(LOG_TAG, "--- onCreate database ---");

        db.execSQL("CREATE TABLE mytable (" +
                "_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT);");

        for (int i = 1; i <= 5; i++) {
            db.execSQL("INSERT INTO mytable (name) VALUES ('Запись " + i + "');");
        }

        db.execSQL("CREATE TABLE regions (" +
                "_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT);");

        db.execSQL("CREATE TABLE countries (" +
                "_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "region_id INTEGER, " +
                "FOREIGN KEY(region_id) REFERENCES regions(_id));");

        db.execSQL("INSERT INTO regions (name) VALUES ('Азия'), ('Европа'), ('Америка');");
        db.execSQL("INSERT INTO countries (name, region_id) VALUES " +
                "('Китай', 1), ('Япония', 1), " +
                "('Россия', 2), ('Германия', 2), " +
                "('США', 3), ('Бразилия', 3);");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    }
}