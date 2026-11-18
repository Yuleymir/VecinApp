package com.example.vecinapp.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "messages")
public class ChatMessage {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String sender;
    public String content;
    public long sentAt;

    public ChatMessage(String sender, String content, long sentAt) {
        this.sender = sender;
        this.content = content;
        this.sentAt = sentAt;
    }
}
