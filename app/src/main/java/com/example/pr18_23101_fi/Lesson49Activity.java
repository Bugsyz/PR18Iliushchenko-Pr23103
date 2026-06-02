package com.example.pr18_23101_fi;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Lesson49Activity extends AppCompatActivity {
    private static final String ATTRIBUTE_NAME_TEXT = "text";
    private static final String ATTRIBUTE_NAME_IMAGE = "image";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lesson48);

        String[] texts = {"Apple", "Banana", "Cherry"};
        int[] images = {android.R.drawable.ic_menu_add, android.R.drawable.ic_menu_delete, android.R.drawable.ic_menu_help};

        ArrayList<Map<String, Object>> data = new ArrayList<>();
        for (int i = 0; i < texts.length; i++) {
            Map<String, Object> m = new HashMap<>();
            m.put(ATTRIBUTE_NAME_TEXT, texts[i]);
            m.put(ATTRIBUTE_NAME_IMAGE, images[i]);
            data.add(m);
        }

        String[] from = {ATTRIBUTE_NAME_TEXT, ATTRIBUTE_NAME_IMAGE};
        int[] to = {R.id.tvText, R.id.ivImg};

        SimpleAdapter adapter = new SimpleAdapter(this, data, R.layout.item48, from, to) {
            @SuppressLint("SetTextI18n")
            @Override
            public void setViewText(TextView v, String text) {
                v.setText("★ " + text);
            }

            @Override
            public void setViewImage(ImageView v, int value) {
                v.setImageResource(value);
            }
        };

        ((ListView) findViewById(R.id.lvMain)).setAdapter(adapter);
    }
}