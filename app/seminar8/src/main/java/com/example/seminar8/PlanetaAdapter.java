package com.example.seminar8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class PlanetaAdapter extends BaseAdapter {
    private Context context;
    private int layoutID;
    private List<Planeta> planete;

    public PlanetaAdapter(Context context, int layoutID, List<Planeta> planete) {
        this.context = context;
        this.layoutID = layoutID;
        this.planete = planete;
    }


    @Override
    public int getCount() {
        return planete.size();
    }

    @Override
    public Object getItem(int position) {
        return planete.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View v = LayoutInflater.from(context).inflate(layoutID, parent, false);

        ImageView imagineIV=v.findViewById(R.id.imagineIV);
        TextView textTV=v.findViewById(R.id.textTV);

        Planeta p = planete.get(position);
        imagineIV.setImageBitmap(p.getImagine());
        textTV.setText(p.getTextAfisat());

        return v;
    }
}
