package com.example.vecinapp.model;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface ChatDao {
    @Query("SELECT * FROM messages ORDER BY sentAt ASC")
    LiveData<List<ChatMessage>> observeAll();

    @Insert
    void insert(ChatMessage message);
}
