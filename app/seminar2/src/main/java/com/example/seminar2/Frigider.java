package com.example.seminar2;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "frigidere")
public class Frigider implements Parcelable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String marca;
    private int pret;
    private int capacitate;
    private String clasa;
    private String culoare;
    private boolean noFrost;
    private boolean smart;
    private float rating;

    public Frigider(String marca, int pret, int capacitate, String clasa, String culoare, boolean noFrost, boolean smart, float rating) {
        this.marca = marca;
        this.pret = pret;
        this.capacitate = capacitate;
        this.clasa = clasa;
        this.culoare = culoare;
        this.noFrost = noFrost;
        this.smart = smart;
        this.rating = rating;
    }

    @Ignore
    protected Frigider(Parcel in) {
        id = in.readInt();
        marca = in.readString();
        pret = in.readInt();
        capacitate = in.readInt();
        clasa = in.readString();
        culoare = in.readString();
        noFrost = in.readByte() != 0;
        smart = in.readByte() != 0;
        rating = in.readFloat();
    }

    public static final Creator<Frigider> CREATOR = new Creator<Frigider>() {
        @Override
        public Frigider createFromParcel(Parcel in) {
            return new Frigider(in);
        }

        @Override
        public Frigider[] newArray(int size) {
            return new Frigider[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(marca);
        dest.writeInt(pret);
        dest.writeInt(capacitate);
        dest.writeString(clasa);
        dest.writeString(culoare);
        dest.writeByte((byte) (noFrost ? 1 : 0));
        dest.writeByte((byte) (smart ? 1 : 0));
        dest.writeFloat(rating);
    }

    public int getId() { return id; }
    public String getMarca() { return marca; }
    public int getPret() { return pret; }
    public int getCapacitate() { return capacitate; }
    public String getClasa() { return clasa; }
    public String getCuloare() { return culoare; }
    public boolean isNoFrost() { return noFrost; }
    public boolean isSmart() { return smart; }
    public float getRating() { return rating; }

    public void setId(int id) { this.id = id; }
    public void setMarca(String marca) { this.marca = marca; }
    public void setPret(int pret) { this.pret = pret; }
    public void setCapacitate(int capacitate) { this.capacitate = capacitate; }
    public void setClasa(String clasa) { this.clasa = clasa; }
    public void setCuloare(String culoare) { this.culoare = culoare; }
    public void setNoFrost(boolean noFrost) { this.noFrost = noFrost; }
    public void setSmart(boolean smart) { this.smart = smart; }
    public void setRating(float rating) { this.rating = rating; }

    @Override
    public String toString() {
        return "Frigider " + marca + ", pret: " + pret + " lei, capacitate: " + capacitate + " l, clasa: " + clasa + ", culoare: " + culoare + ", no frost: " + noFrost + ", smart: " + smart + ", rating: " + rating;
    }
}
