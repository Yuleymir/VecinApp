package com.example.vecinapp.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "publicaciones")
public class Publicacion {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String title;
    public String description;
    public String category;
    public String type;
    public String operation;
    public double price;
    public String condition;
    public String neighborhood;
    public double distanceKm;
    public String contactName;
    public boolean available;
    public int ratingTotal;
    public int ratingCount;
    public long createdAt;

    public Publicacion(String title, String description, String category, String type, String operation, double price, String condition, String neighborhood, double distanceKm, String contactName, boolean available, int ratingTotal, int ratingCount, long createdAt) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.type = type;
        this.operation = operation;
        this.price = price;
        this.condition = condition;
        this.neighborhood = neighborhood;
        this.distanceKm = distanceKm;
        this.contactName = contactName;
        this.available = available;
        this.ratingTotal = ratingTotal;
        this.ratingCount = ratingCount;
        this.createdAt = createdAt;
    }
}
