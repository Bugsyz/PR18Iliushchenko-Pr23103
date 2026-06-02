package com.example.pr18_23101_fi;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.SimpleAdapter;
import java.util.List;
import java.util.Map;

public class MySimpleAdapter extends SimpleAdapter {
    public MySimpleAdapter(Context context, List<? extends Map<String, ?>> data, int resource, String[] from, int[] to) {
        super(context, data, resource, from, to);
    }

    public void setViewImage(View v, String value) {
        if (v instanceof CheckBox) {
            ((CheckBox) v).setChecked(Boolean.parseBoolean(value));
        } else {
            super.setViewImage((ImageView) v, value);
        }
    }
}