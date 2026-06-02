package com.example.pr18_23101_fi;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cursoradapter.widget.SimpleCursorAdapter;

public class Lesson52Activity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lesson48);

        DBHelper dbHelper = new DBHelper(this);
        Cursor c = dbHelper.getReadableDatabase().query("mytable", null, null, null, null, null, null);

        String[] from = {"name"};
        int[] to = {R.id.tvText};

        SimpleCursorAdapter adapter = new SimpleCursorAdapter(this, R.layout.item48, c, from, to, 0);
        ((ListView) findViewById(R.id.lvMain)).setAdapter(adapter);
    }
}