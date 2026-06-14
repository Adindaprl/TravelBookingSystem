package com.Lat1;

public class FlightReservation extends Reservation {
    private Flight flight;

    public FlightReservation(int confirmationNumber, String customerName, Flight flight) {
        super(confirmationNumber, customerName);
        this.flight = flight;
    }

    @Override
    public String getDetails() {
        return "Flight " + flight.getFlightNumber() + " to " + flight.getDestination();
    }
}