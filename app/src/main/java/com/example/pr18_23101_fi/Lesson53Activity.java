package com.example.pr18_23101_fi;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ExpandableListView;
import androidx.appcompat.app.AppCompatActivity;
import android.database.sqlite.SQLiteDatabase;
import android.widget.SimpleCursorTreeAdapter;

public class Lesson53Activity extends AppCompatActivity {

    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson53);

        dbHelper = new DBHelper(this);
        ExpandableListView expandableListView = findViewById(R.id.elvMain);

        // Получаем курсор для групп (regions)
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        @SuppressLint("Recycle") Cursor groupCursor = db.query(
                "regions",
                new String[]{"id", "name"},
                null, null, null, null,
                "name ASC"
        );

        // Получаем курсор для дочерних элементов (countries)
        @SuppressLint("Recycle") Cursor childCursor = db.query(
                "countries",
                new String[]{"id", "name", "region_id"},
                null, null, null, null,
                "name ASC"
        );

        // Создаём адаптер
        SimpleCursorTreeAdapter adapter = new SimpleCursorTreeAdapter(
                this,
                groupCursor,
                R.layout.group_item,
                new String[]{"name"},  // столбцы для отображения группы
                new int[]{R.id.tvGroup},  // ID TextView в group_item
                R.layout.child_item,
                new String[]{"name"},  // столбцы для отображения дочернего элемента
                new int[]{R.id.tvChild}  // ID TextView в child_item
        ) {
            @Override
            protected Cursor getChildrenCursor(Cursor groupCursor) {
                // Для каждой группы получаем дочерние элементы по region_id
                long groupId = groupCursor.getLong(groupCursor.getColumnIndexOrThrow("id"));
                SQLiteDatabase db = dbHelper.getReadableDatabase();
                return db.query(
                        "countries",
                        new String[]{"id", "name", "region_id"},
                        "region_id = ?",
                        new String[]{String.valueOf(groupId)},
                        null, null,
                        "name ASC"
                );
            }
        };

        expandableListView.setAdapter(adapter);
        expandableListView.expandGroup(0); // раскрыть первую группу при старте
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        dbHelper.close();
    }
}