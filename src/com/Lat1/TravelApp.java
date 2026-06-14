package com.Lat1;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TravelApp {
    private List<Flight> flights = new ArrayList<>();
    private List<Hotel> hotels = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();
    private Random random = new Random();

    public TravelApp() {
        // Memasukkan data awal (Flight: FlightNumber, Airline, Destination, Price)
        flights.add(new Flight("GA101", "Garuda Indonesia", "Bali", 1500000));
        flights.add(new Flight("AA303", "AirAsia", "Bali", 800000));
        flights.add(new Flight("GA202", "Garuda Indonesia", "Surabaya", 900000));

        // Memasukkan data awal (Hotel: HotelId, HotelName, Location, PricePerNight)
        hotels.add(new Hotel("H001", "Hotel Grand Bali", "Bali", 1200000));
        hotels.add(new Hotel("H002", "Hotel Suka Maju", "Surabaya", 500000));
    }

    // 1. Search Flight (Format Tabel)
    public void searchFlight(String destination) {
        System.out.println("\n+-------------------------------------------------------------+");
        System.out.printf("| %-12s | %-20s | %-10s | %-10s |\n", "FLIGHT NO", "AIRLINE", "DESTINATION", "PRICE");
        System.out.println("+-------------------------------------------------------------+");
        
        boolean found = false;
        for (Flight f : flights) {
            if (f.getDestination().equalsIgnoreCase(destination)) {
                System.out.printf("| %-12s | %-20s | %-11s | Rp%-8d |\n", 
                        f.getFlightNumber(), f.getAirline(), f.getDestination(), f.getPrice());
                found = true;
            }
        }
        
        if (!found) {
            System.out.printf("| %-57s |\n", "No flights found to " + destination);
        }
        System.out.println("+-------------------------------------------------------------+");
    }

    // 2. Search Hotel (Format Tabel)
    public void searchHotel(String location) {
        System.out.println("\n+-------------------------------------------------------------+");
        System.out.printf("| %-10s | %-25s | %-10s | %-10s |\n", "HOTEL ID", "HOTEL NAME", "LOCATION", "PRICE/NIGHT");
        System.out.println("+-------------------------------------------------------------+");
        
        boolean found = false;
        for (Hotel h : hotels) {
            if (h.getLocation().equalsIgnoreCase(location)) {
                System.out.printf("| %-10s | %-25s | %-10s | Rp%-8d |\n", 
                        h.getHotelId(), h.getHotelName(), h.getLocation(), h.getPricePerNight());
                found = true;
            }
        }
        
        if (!found) {
            System.out.printf("| %-57s |\n", "No hotels found in " + location);
        }
        System.out.println("+-------------------------------------------------------------+");
    }

    // 3. Book Flight
    public void bookFlight(String flightNumber, String passengerName) {
        for (Flight f : flights) {
            if (f.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                int confNum = 100000 + random.nextInt(900000); 
                Reservation res = new FlightReservation(confNum, passengerName, f);
                reservations.add(res);
                System.out.println("\n>>> [SUCCESS] Flight Reservation Created! Confirmation Number: " + confNum);
                return;
            }
        }
        System.out.println("\n>>> [ERROR] Flight Number Not Found!");
    }

    // 4. Book Hotel
    public void bookHotel(String hotelId, String guestName, String checkIn, String checkOut) {
        for (Hotel h : hotels) {
            if (h.getHotelId().equalsIgnoreCase(hotelId)) {
                int confNum = 100000 + random.nextInt(900000);
                Reservation res = new HotelReservation(confNum, guestName, h, checkIn, checkOut);
                reservations.add(res);
                System.out.println("\n>>> [SUCCESS] Hotel Reservation Created! Confirmation Number: " + confNum);
                return;
            }
        }
        System.out.println("\n>>> [ERROR] Hotel ID Not Found!");
    }

    // 5. Cancel Reservation
    public void cancelReservation(int confirmationNumber) throws ReservationNotFoundException {
        for (Reservation r : reservations) {
            if (r.getConfirmationNumber() == confirmationNumber) {
                reservations.remove(r);
                System.out.println("\n>>> [SUCCESS] Reservation " + confirmationNumber + " Cancelled.");
                return;
            }
        }
        throw new ReservationNotFoundException(">>> [ERROR] Reservation with Code " + confirmationNumber + " Not Found!");
    }

    // 6. View Reservation (Format Tabel)
    public void viewReservation() {
        System.out.println("\n+---------------------------------------------------------------------------------+");
        System.out.printf("| %-10s | %-15s | %-15s | %-32s |\n", "CODE", "TYPE", "CUSTOMER", "DETAILS");
        System.out.println("+---------------------------------------------------------------------------------+");
        
        if (reservations.isEmpty()) {
            System.out.printf("| %-79s |\n", "No active reservations found.");
        } else {
            for (Reservation r : reservations) {
                String type = (r instanceof FlightReservation) ? "Flight" : "Hotel";
                System.out.printf("| %-10d | %-15s | %-15s | %-32s |\n", 
                        r.getConfirmationNumber(), type, r.getCustomerName(), r.getDetails());
            }
        }
        System.out.println("+---------------------------------------------------------------------------------+");
    }
}