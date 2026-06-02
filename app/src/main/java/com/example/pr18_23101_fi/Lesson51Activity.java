package com.example.pr18_23101_fi;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Lesson51Activity extends AppCompatActivity {
    private static final String ATTRIBUTE_NAME_TEXT = "text";
    private static final String ATTRIBUTE_NAME_CHECKED = "checked";
    private static final String ATTRIBUTE_NAME_IMAGE = "image";

    private ArrayList<Map<String, Object>> data;
    private SimpleAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lesson51);

        data = new ArrayList<>();
        initData();

        String[] from = {ATTRIBUTE_NAME_TEXT, ATTRIBUTE_NAME_CHECKED, ATTRIBUTE_NAME_IMAGE};
        int[] to = {R.id.tvText, R.id.chbChecked, R.id.ivImg};

        adapter = new MySimpleAdapter(this, data, R.layout.item48, from, to);
        ListView lv = findViewById(R.id.lvMain);
        lv.setAdapter(adapter);

        findViewById(R.id.btnAdd).setOnClickListener(v -> {
            Map<String, Object> m = new HashMap<>();
            m.put(ATTRIBUTE_NAME_TEXT, "Новый элемент");
            m.put(ATTRIBUTE_NAME_CHECKED, false);
            m.put(ATTRIBUTE_NAME_IMAGE, android.R.drawable.ic_input_add);
            data.add(m);
            adapter.notifyDataSetChanged();
        });

        findViewById(R.id.btnDel).setOnClickListener(v -> {
            if (!data.isEmpty()) {
                data.remove(data.size() - 1);
                adapter.notifyDataSetChanged();
            }
        });
    }

    private void initData() {
        String[] texts = {"Первый", "Второй", "Третий"};
        boolean[] checked = {false, true, false};
        int[] images = {android.R.drawable.ic_menu_agenda, android.R.drawable.ic_menu_always_landscape_portrait, android.R.drawable.ic_menu_call};

        for (int i = 0; i < texts.length; i++) {
            Map<String, Object> m = new HashMap<>();
            m.put(ATTRIBUTE_NAME_TEXT, texts[i]);
            m.put(ATTRIBUTE_NAME_CHECKED, checked[i]);
            m.put(ATTRIBUTE_NAME_IMAGE, images[i]);
            data.add(m);
        }
    }
}