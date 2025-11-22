package com.example.HighwayBusManagementSystem.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "announcements")
public class Announcement {
    @Id
    private String id;
    private String title;
    private String message;

    // Constructors, getters, setters
    public Announcement() {}
    public Announcement(String title, String message) {
        this.title = title;
        this.message = message;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
