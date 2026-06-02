package com.example.pr18_23101_fi;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Lesson54Activity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lesson48);

        String[] items = {"Пункт A", "Пункт B", "Пункт C"};
        CustomAdapter adapter = new CustomAdapter(items);
        ((ListView) findViewById(R.id.lvMain)).setAdapter(adapter);
    }

    class CustomAdapter extends BaseAdapter {
        private final String[] items;

        public CustomAdapter(String[] items) {
            this.items = items;
        }

        @Override
        public int getCount() { return items.length; }
        @Override
        public Object getItem(int position) { return items[position]; }
        @Override
        public long getItemId(int position) { return position; }

        @SuppressLint("SetTextI18n")
        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(Lesson54Activity.this)
                        .inflate(R.layout.item48, parent, false);
            }
            ((TextView) convertView.findViewById(R.id.tvText)).setText("КАСТОМ: " + items[position]);
            convertView.findViewById(R.id.chbChecked).setVisibility(View.GONE);
            ((ImageView) convertView.findViewById(R.id.ivImg))
                    .setImageResource(android.R.drawable.ic_menu_info_details);
            return convertView;
        }
    }
}