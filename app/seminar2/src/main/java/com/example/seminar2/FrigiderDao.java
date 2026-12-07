package com.example.seminar2;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface FrigiderDao {
    @Insert
    void insert(Frigider frigider);

    @Query("SELECT * FROM frigidere")
    List<Frigider> getAll();

    @Query("SELECT * FROM frigidere WHERE marca = :marca LIMIT 1")
    Frigider getByMarca(String marca);

    @Update
    void update(Frigider frigider);

    @Delete
    void delete(Frigider frigider);

    @Query("DELETE FROM frigidere")
    void deleteAll();
}
