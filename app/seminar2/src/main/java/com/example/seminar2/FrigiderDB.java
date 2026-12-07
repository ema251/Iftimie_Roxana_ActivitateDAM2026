package com.example.seminar2;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Frigider.class}, version = 1, exportSchema = false)
public abstract class FrigiderDB extends RoomDatabase {
    private static FrigiderDB instanta;

    public abstract FrigiderDao getFrigiderDao();

    public static FrigiderDB getInstanta(Context context) {
        if (instanta == null) {
            instanta = Room.databaseBuilder(context, FrigiderDB.class, "frigidere.db")
                    .allowMainThreadQueries()
                    .build();
        }
        return instanta;
    }
}
