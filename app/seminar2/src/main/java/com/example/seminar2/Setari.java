package com.example.seminar2;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Setari {

    public static int getMarime(Context context) {
        SharedPreferences sp = context.getSharedPreferences("setari", Context.MODE_PRIVATE);
        return sp.getInt("marime", 16);
    }

    public static int getCuloare(Context context) {
        SharedPreferences sp = context.getSharedPreferences("setari", Context.MODE_PRIVATE);
        String culoare = sp.getString("culoare", "Negru");

        if (culoare.equals("Rosu")) {
            return Color.RED;
        } else if (culoare.equals("Albastru")) {
            return Color.BLUE;
        } else if (culoare.equals("Verde")) {
            return Color.GREEN;
        } else {
            return Color.BLACK;
        }
    }

    public static void aplica(AppCompatActivity activitate) {
        int marime = getMarime(activitate);
        int culoare = getCuloare(activitate);

        ViewGroup layout = activitate.findViewById(R.id.main);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View v = layout.getChildAt(i);
            if (v instanceof TextView) {
                TextView tv = (TextView) v;
                tv.setTextSize(marime);
                tv.setTextColor(culoare);
            }
        }
    }
}
