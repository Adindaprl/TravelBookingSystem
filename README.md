# Travel Booking System

## Description

Travel Booking System adalah aplikasi berbasis Java yang digunakan untuk melakukan pencarian dan pemesanan tiket penerbangan serta hotel.

---

## Features

- Search Flight
- Search Hotel
- Book Flight
- Book Hotel
- Cancel Reservation
- View Reservation

---

## OOP Concepts Used

### Interface
- Bookable

### Abstract Class
- Reservation

### Sealed Class
- Reservation

### Final Class
- ConfirmationGenerator

### Inheritance
- FlightReservation extends Reservation
- HotelReservation extends Reservation

### Polymorphism
- display()

### Lambda Expression
- searchFlight()
- searchHotel()

### Pattern Matching
- instanceof FlightReservation fr
- instanceof HotelReservation hr

### Custom Exception
- ReservationNotFoundException

### Collection Framework
- ArrayList

---

## Project Structure

src/com/Lat1/

- Main.java
- TravelApp.java
- Flight.java
- Hotel.java
- Reservation.java
- FlightReservation.java
- HotelReservation.java
- Bookable.java
- ConfirmationGenerator.java
- ReservationNotFoundException.java

---

## Requirements

- Java 17
- Visual Studio Code

---

## Compile

```bash
javac src/com/Lat1/*.java
```

## Run

```bash
java -cp src com.Lat1.Main
```

---

## Sample Menu

1. Search Flight
2. Search Hotel
3. Book Flight
4. Book Hotel
5. Cancel Reservation
6. View Reservation
7. Exit

---

## Author

2802652152 - Kiki Kurniawan