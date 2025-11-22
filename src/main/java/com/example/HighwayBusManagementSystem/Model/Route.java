package com.example.HighwayBusManagementSystem.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "routes")
public class Route {
    @Id
    private String id;
    private String source;
    private String destination;

    // Constructors, getters, setters
    public Route() {}
    public Route(String source, String destination) {
        this.source = source;
        this.destination = destination;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
}
