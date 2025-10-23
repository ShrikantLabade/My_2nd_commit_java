package com.vehicleService;

import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

public class BookingManager implements BookingSummary {
    
    List<Booking> bookings;
    SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
    String FILENAME = "bookings.txt";

    public BookingManager() {
        this.bookings = new ArrayList<>();
        // Load bookings on initialization
        loadBookings();
    }

   
    public void addBooking(String customerName, int vehicleNo, ServiceType serviceType, String dateString) 
            throws InvalidInputException {
        
        // Input Validation
        if (customerName == null) {
            throw new InvalidInputException("Customer name cannot be empty.");
        }
        if (vehicleNo <= 0) {
            throw new InvalidInputException("Vehicle number must be positive.");
        }

        try {
            Date serviceDate = dateFormat.parse(dateString);

            // Create and add the new booking
            Booking newBooking = new VehicleBooking(customerName, vehicleNo, serviceType, serviceDate);
            bookings.add(newBooking);
            System.out.println("Booking added successfully! ");
            saveBookings(); // Save immediately after adding
            
        } catch (ParseException e) {
            throw new InvalidInputException("Invalid date format. Use DD-MM-YYYY.");
        }
    }

    
    public void removeBooking(int bookingId) throws BookingNotFoundException {
        // Remove the booking based on the predicate
        boolean removed = bookings.removeIf(booking -> booking.getBooking_Id() == bookingId);

        if (removed) {
            System.out.println(" Booking ID " + bookingId + " removed successfully.");
            saveBookings(); // Save immediately after removing
        } else {
            throw new BookingNotFoundException("Booking with ID " + bookingId + " not found.");
        }
    }

    
    public void displayAllBookingsSorted() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings to display.");
            return;
        }

        List<Booking> sortedBookings = new ArrayList<>(bookings);
        Collections.sort(sortedBookings, (b1, b2) -> b1.getServiceDate().compareTo(b2.getServiceDate()));//sorting by date
        
        System.out.println("\n--- All Bookings (Sorted by Date) ---");
        for (Booking b : sortedBookings) {
            // Re-format the date for display using SimpleDateFormat
            String formattedDate = dateFormat.format(b.getServiceDate());
            System.out.printf("ID: %d | Customer: %s | Vehicle: %d | Type: %s | Date: %s | Cost: $%.2f\n",
                    b.getBooking_Id(), b.getCustomerName(), b.getVehicleNo(), b.getServiceType(), formattedDate, b.getServiceCost());
        }
        System.out.println("-------------------------------------\n");
    }

   
    public void displaySummary() {
        displayBookingSummary(this.bookings);
    }
    
    // ----------------- File Handling -----------------

    
    public void saveBookings() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILENAME))) {
            for (Booking booking : bookings) {
                // Prepare a delimited string for saving
                String line = String.format("%d,%s,%d,%s,%s,%.2f",
                        booking.getBooking_Id(),
                        booking.getCustomerName(),
                        booking.getVehicleNo(),
                        booking.getServiceType().name(),
                        dateFormat.format(booking.getServiceDate()), // Use SimpleDateFormat for consistency
                        booking.getServiceCost());
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Bookings successfully saved to " + FILENAME);
        } catch (IOException e) {
            System.err.println("Error saving bookings: " + e.getMessage());
        }
    }

    public void loadBookings() {
        File file = new File(FILENAME);
        if (!file.exists()) {
            
            return;
        }
        
        

        try (BufferedReader reader = new BufferedReader(new FileReader(FILENAME))) {
            String line;
            int maxId = Booking.BOOKING_COUNT; // To update the static counter
            
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 6) continue; // Skip malformed lines

                try {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    int vehicleNo = Integer.parseInt(parts[2]);
                    ServiceType type = ServiceType.valueOf(parts[3]);
                    Date date = dateFormat.parse(parts[4]);
                    double cost = Double.parseDouble(parts[5]);
                    
                    
                    
                    VehicleBooking loadedBooking = new VehicleBooking(name, vehicleNo, type, date);
                    loadedBooking.setBooking_Id(id); // Set the loaded ID
                    loadedBooking.setServiceCost(cost); // Set the loaded cost
                    
                    bookings.add(loadedBooking);
                    
                    // Update the max ID to ensure new bookings start from the next available number
                    if (id >= maxId) {
                        maxId = id + 1;
                    }

                } catch (ParseException | IllegalArgumentException e) {
                    System.err.println("Skipping malformed booking line: " + line);
                }
            }
            
            Booking.BOOKING_COUNT = maxId;
            

        } catch (IOException e) {
            System.err.println("Error loading bookings: " + e.getMessage());
        }
    }
}
