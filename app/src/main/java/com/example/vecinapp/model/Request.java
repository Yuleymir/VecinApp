package com.example.vecinapp.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "requests")
public class Request {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String title;
    public String description;
    public String category;
    public String neighborhood;
    public String requester;
    public long createdAt;

    public Request(String title, String description, String category, String neighborhood, String requester, long createdAt) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.neighborhood = neighborhood;
        this.requester = requester;
        this.createdAt = createdAt;
    }
}
