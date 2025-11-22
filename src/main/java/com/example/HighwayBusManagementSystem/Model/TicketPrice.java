package com.example.HighwayBusManagementSystem.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "ticketPrices")
public class TicketPrice {
    @Id
    private String id;
    private String route;
    private double price;

    // Constructors, getters, setters
    public TicketPrice() {}
    public TicketPrice(String route, double price) {
        this.route = route;
        this.price = price;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
