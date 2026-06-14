package com.Lat1;

public class Hotel {
    private String hotelId;
    private String hotelName;
    private String location;
    private int pricePerNight;

    public Hotel(String hotelId, String hotelName, String location, int pricePerNight) {
        this.hotelId = hotelId;
        this.hotelName = hotelName;
        this.location = location;
        this.pricePerNight = pricePerNight;
    }

    public String getHotelId() { 
        return hotelId; 
    }
    
    public String getHotelName() { 
        return hotelName; 
    }
    
    public String getLocation() { 
        return location; 
    }
    
    public int getPricePerNight() { 
        return pricePerNight; 
    }
}