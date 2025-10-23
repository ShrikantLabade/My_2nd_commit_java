package com.vehicleService;

import java.util.List;

public interface BookingService {
	public void addBooking(Booking b);
	public void removeBooking(int id);
	public void listBookings();
	
	default void displayBookingSummary(List<Booking> bookings) {
        System.out.println("\n--- Booking Summary ---");
        
        if (bookings.isEmpty()) {
            System.out.println("No bookings recorded.");
            return;
        }

        System.out.println("Total Bookings: " + bookings.size());
        
        

//        Map<ServiceType, Long> countsByType = bookings.stream()
//                .collect(Collectors.groupingBy(Booking::getServiceType, Collectors.counting()));
//
//        System.out.println("\nBookings Count by Service Type:");
//        for (Map.Entry<ServiceType, Long> entry : countsByType.entrySet()) {
//            System.out.printf("  - %s: %d\n", entry.getKey(), entry.getValue());
//        }
        System.out.println("-----------------------\n");
    }
	
}









