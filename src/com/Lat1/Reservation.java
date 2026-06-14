package com.Lat1;

public abstract class Reservation {
    private int confirmationNumber;
    private String customerName;

    public Reservation(int confirmationNumber, String customerName) {
        this.confirmationNumber = confirmationNumber;
        this.customerName = customerName;
    }

    public int getConfirmationNumber() { return confirmationNumber; }
    public String getCustomerName() { return customerName; }
    
    public abstract String getDetails();
}