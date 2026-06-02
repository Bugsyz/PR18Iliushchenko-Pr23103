package com.example.pr18_23101_fi;

import android.os.Bundle;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Lesson48Activity extends AppCompatActivity {
    private static final String ATTRIBUTE_NAME_TEXT = "text";
    private static final String ATTRIBUTE_NAME_CHECKED = "checked";
    private static final String ATTRIBUTE_NAME_IMAGE = "image";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lesson48);

        ArrayList<Map<String, Object>> data = getMaps();

        String[] from = {ATTRIBUTE_NAME_TEXT, ATTRIBUTE_NAME_CHECKED, ATTRIBUTE_NAME_IMAGE};
        int[] to = {R.id.tvText, R.id.chbChecked, R.id.ivImg};

        MySimpleAdapter adapter = new MySimpleAdapter(this, data, R.layout.item48, from, to);
        ((ListView) findViewById(R.id.lvMain)).setAdapter(adapter);
    }

    @NonNull
    private static ArrayList<Map<String, Object>> getMaps() {
        String[] texts = {"Элемент 1", "Элемент 2", "Элемент 3"};
        boolean[] checked = {true, false, true};
        int[] images = {android.R.drawable.ic_menu_camera, android.R.drawable.ic_menu_gallery, android.R.drawable.ic_menu_slideshow};

        ArrayList<Map<String, Object>> data = new ArrayList<>();
        for (int i = 0; i < texts.length; i++) {
            Map<String, Object> m = new HashMap<>();
            m.put(ATTRIBUTE_NAME_TEXT, texts[i]);
            m.put(ATTRIBUTE_NAME_CHECKED, checked[i]);
            m.put(ATTRIBUTE_NAME_IMAGE, images[i]);
            data.add(m);
        }
        return data;
    }
}