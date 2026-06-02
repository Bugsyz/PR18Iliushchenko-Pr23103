package com.example.pr18_23101_fi;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Lesson50Activity extends AppCompatActivity {
    private static final String ATTRIBUTE_NAME_TEXT = "text";
    private static final String ATTRIBUTE_NAME_IMAGE = "image";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lesson48);

        String[] texts = {"Dog", "Cat", "Bird"};
        int[] images = {android.R.drawable.ic_menu_myplaces, android.R.drawable.ic_menu_mapmode, android.R.drawable.ic_menu_directions};

        ArrayList<Map<String, Object>> data = new ArrayList<>();
        for (int i = 0; i < texts.length; i++) {
            Map<String, Object> m = new HashMap<>();
            m.put(ATTRIBUTE_NAME_TEXT, texts[i]);
            m.put(ATTRIBUTE_NAME_IMAGE, images[i]);
            data.add(m);
        }

        String[] from = {ATTRIBUTE_NAME_TEXT, ATTRIBUTE_NAME_IMAGE};
        int[] to = {R.id.tvText, R.id.ivImg};

        SimpleAdapter adapter = new SimpleAdapter(this, data, R.layout.item48, from, to);
        adapter.setViewBinder(new SimpleAdapter.ViewBinder() {
            @SuppressLint("SetTextI18n")
            @Override
            public boolean setViewValue(View view, Object data, String textRepresentation) {
                if (view.getId() == R.id.tvText) {
                    ((TextView) view).setText("→ " + data.toString());
                    return true;
                }
                return false;
            }
        });

        ((ListView) findViewById(R.id.lvMain)).setAdapter(adapter);
    }
}