package com.Lat1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        TravelApp app = new TravelApp();

        while (true) {

            System.out.println("\n===== TRAVEL BOOKING SYSTEM =====");
            System.out.println("1. Search Flight");
            System.out.println("2. Search Hotel");
            System.out.println("3. Book Flight");
            System.out.println("4. Book Hotel");
            System.out.println("5. Cancel Reservation");
            System.out.println("6. View Reservation");
            System.out.println("7. Exit");

            System.out.print("Choose: ");
            int choice = Integer.parseInt(input.nextLine());

            switch (choice) {

                case 1 -> {
                    System.out.print("Destination (type 'exit' to cancel): ");
                    String destination = input.nextLine();
                    if (destination.equalsIgnoreCase("exit")) {
                        System.out.println("Operation cancelled. Returning to main menu...");
                        break;
                    }

                    app.searchFlight(destination);
                }

                case 2 -> {
                    System.out.print("Location (type 'exit' to cancel): ");
                    String location = input.nextLine();
                    if (location.equalsIgnoreCase("exit")) {
                        System.out.println("Operation cancelled. Returning to main menu...");
                        break;
                    }

                    app.searchHotel(location);
                }

                case 3 -> {
                    System.out.print("Flight Number (type 'exit' to cancel): ");
                    String flightNumber = input.nextLine();
                    if (flightNumber.equalsIgnoreCase("exit")) {
                        System.out.println("Operation cancelled. Returning to main menu...");
                        break;
                    }

                    System.out.print("Passenger Name (type 'exit' to cancel): ");
                    String passengerName = input.nextLine();
                    if (passengerName.equalsIgnoreCase("exit")) {
                        System.out.println("Operation cancelled. Returning to main menu...");
                        break;
                    }

                    app.bookFlight(flightNumber, passengerName);
                }

                case 4 -> {
                    System.out.print("Hotel ID (type 'exit' to cancel): ");
                    String hotelId = input.nextLine();
                    if (hotelId.equalsIgnoreCase("exit")) {
                        System.out.println("Operation cancelled. Returning to main menu...");
                        break;
                    }

                    System.out.print("Guest Name (type 'exit' to cancel): ");
                    String guestName = input.nextLine();
                    if (guestName.equalsIgnoreCase("exit")) {
                        System.out.println("Operation cancelled. Returning to main menu...");
                        break;
                    }

                    System.out.print("Check In Date (YYYY-MM-DD) (type 'exit' to cancel): ");
                    String checkIn = input.nextLine();
                    if (checkIn.equalsIgnoreCase("exit")) {
                        System.out.println("Operation cancelled. Returning to main menu...");
                        break;
                    }

                    System.out.print("Check Out Date (YYYY-MM-DD) (type 'exit' to cancel): ");
                    String checkOut = input.nextLine();
                    if (checkOut.equalsIgnoreCase("exit")) {
                        System.out.println("Operation cancelled. Returning to main menu...");
                        break;
                    }

                    app.bookHotel(
                            hotelId,
                            guestName,
                            checkIn,
                            checkOut);
                }

                case 5 -> {
                    try {
                        System.out.print("Confirmation Number (type 'exit' to cancel): ");
                        String rawInput = input.nextLine();
                        if (rawInput.equalsIgnoreCase("exit")) {
                            System.out.println("Operation cancelled. Returning to main menu...");
                            break;
                        }

                        int confirmationNumber = Integer.parseInt(rawInput);
                        app.cancelReservation(confirmationNumber);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Confirmation number must be a number.");
                    } catch (ReservationNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }

                case 6 -> app.viewReservation();

                case 7 -> {
                    System.out.println("Thank you for using Travel Booking System");
                    input.close();
                    System.exit(0);
                }

                default -> System.out.println("Invalid Menu");
            }
        }
    }
}