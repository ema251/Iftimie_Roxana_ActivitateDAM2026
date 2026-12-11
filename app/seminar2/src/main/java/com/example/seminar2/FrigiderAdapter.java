package com.example.seminar2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RatingBar;
import android.widget.TextView;

import java.util.List;

public class FrigiderAdapter extends BaseAdapter {
    private Context context;
    private int layoutID;
    private List<Frigider> frigidere;

    public FrigiderAdapter(Context context, int layoutID, List<Frigider> frigidere) {
        this.context = context;
        this.layoutID = layoutID;
        this.frigidere = frigidere;
    }

    @Override
    public int getCount() {
        return frigidere.size();
    }

    @Override
    public Object getItem(int position) {
        return frigidere.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View v = LayoutInflater.from(context).inflate(layoutID, parent, false);

        TextView marcaTV = v.findViewById(R.id.item_marca_TV);
        TextView pretTV = v.findViewById(R.id.item_pret_TV);
        TextView detaliiTV = v.findViewById(R.id.item_detalii_TV);
        RatingBar ratingRB = v.findViewById(R.id.item_rating_RB);

        Frigider f = frigidere.get(position);
        marcaTV.setText(f.getMarca());
        pretTV.setText(f.getPret() + " lei");
        String detalii = f.getCapacitate() + " l | clasa " + f.getClasa() + " | " + f.getCuloare();
        if (f.isNoFrost()) detalii += " | No Frost";
        if (f.isSmart()) detalii += " | Smart";
        detaliiTV.setText(detalii);
        ratingRB.setRating(f.getRating());

        int marime = Setari.getMarime(context);
        int culoare = Setari.getCuloare(context);
        marcaTV.setTextSize(marime);
        marcaTV.setTextColor(culoare);
        pretTV.setTextSize(marime);
        pretTV.setTextColor(culoare);
        detaliiTV.setTextSize(marime);
        detaliiTV.setTextColor(culoare);

        return v;
    }
}
