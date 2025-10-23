package com.vehicleService;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public interface BookingSummary {
    
  
    default void displayBookingSummary(List<Booking> bookings) {
        System.out.println("\n--- Booking Summary ---");
        
        if (bookings.isEmpty()) {
            System.out.println("No bookings recorded.");
            return;
        }

        System.out.println("Total Bookings: " + bookings.size());

        Map<ServiceType, Long> countsByType = bookings.stream()//using map for mapping service type and associated count
                .collect(Collectors.groupingBy(Booking::getServiceType, Collectors.counting()));

        System.out.println("\nBookings Count by Service Type:");
        for (Map.Entry<ServiceType, Long> entry : countsByType.entrySet()) {//iterating map
            System.out.printf("  - %s: %d\n", entry.getKey(), entry.getValue());
        }
        System.out.println("-----------------------\n");
    }
}
