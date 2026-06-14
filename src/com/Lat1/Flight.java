package com.Lat1;

public class Flight {
    private String flightNumber;
    private String airline;
    private String destination;
    private int price;

    public Flight(String flightNumber, String airline, String destination, int price) {
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.destination = destination;
        this.price = price;
    }

    public String getFlightNumber() { 
        return flightNumber; 
    }
    
    public String getAirline() { 
        return airline; 
    }
    
    public String getDestination() { 
        return destination; 
    }
    
    public int getPrice() { 
        return price; 
    }
}