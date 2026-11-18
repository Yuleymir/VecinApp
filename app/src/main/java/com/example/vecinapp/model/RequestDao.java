package com.example.vecinapp.model;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface RequestDao {
    @Query("SELECT * FROM requests ORDER BY createdAt DESC")
    LiveData<List<Request>> observeAll();

    @Insert
    long insert(Request request);
}
