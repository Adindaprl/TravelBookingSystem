package com.Lat1;

public class HotelReservation extends Reservation {
    private Hotel hotel;
    private String checkIn;
    private String checkOut;

    public HotelReservation(int confirmationNumber, String customerName, Hotel hotel, String checkIn, String checkOut) {
        super(confirmationNumber, customerName);
        this.hotel = hotel;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    @Override
    public String getDetails() {
        return hotel.getHotelName() + " (" + checkIn + " to " + checkOut + ")";
    }
}