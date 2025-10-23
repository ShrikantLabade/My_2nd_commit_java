package com.vehicleService;

public class BookingNotFoundException extends Exception {
    public BookingNotFoundException(String msg) {
        System.out.println(msg);
    }
}
