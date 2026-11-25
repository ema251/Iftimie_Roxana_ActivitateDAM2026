package com.example.seminar8;

import android.graphics.Bitmap;

public class Planeta {
    private String textAfisat;
    private Bitmap imagine;
    private String link;

    public Planeta(Bitmap imagine, String link, String textAfisat) {
        this.imagine = imagine;
        this.link = link;
        this.textAfisat = textAfisat;
    }

    public Bitmap getImagine() {
        return imagine;
    }

    public String getLink() {
        return link;
    }

    public String getTextAfisat() {
        return textAfisat;
    }


}
