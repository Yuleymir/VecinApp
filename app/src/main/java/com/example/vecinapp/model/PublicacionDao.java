package com.example.vecinapp.model;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface PublicacionDao {
    @Query("SELECT * FROM publicaciones ORDER BY createdAt DESC")
    LiveData<List<Publicacion>> observeAll();

    @Query("SELECT * FROM publicaciones WHERE id = :listingId LIMIT 1")
    Publicacion findById(int listingId);

    @Insert
    long insert(Publicacion listing);

    @Update
    void update(Publicacion listing);

    @Delete
    void delete(Publicacion listing);

    @Query("SELECT COUNT(*) FROM publicaciones")
    int count();
}
