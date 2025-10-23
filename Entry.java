package com.vehicleService;

import java.util.Scanner;

public class Entry {
	static BookingManager manager = new BookingManager();
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
	 
	        System.out.println(" .............Vehicle Service Booking System................. ");
	        int choice;

	        do {
	            displayMenu();
	            try {
	                choice = scanner.nextInt();
	                System.out.println(); 
	                
	                switch (choice) {
	                    case 1:
	                        addBooking();
	                        break;
	                    case 2:
	                        removeBooking();
	                        break;
	                    case 3:
	                        manager.displayAllBookingsSorted();
	                        break;
	                    case 4:
	                        manager.displaySummary(); // Uses the default interface method
	                        break;
	                    case 5:
	                        manager.saveBookings();
	                        break;
	                    case 6:
	                        System.out.println("Exit");
	                        break;
	                    default:
	                        System.err.println("Invalid choice.");
	                }
	            } catch (NumberFormatException e) {
	                System.err.println("Invalid input. Please enter a number.");
	                choice = 0; 
	            }
	        } while (choice != 6);
	        
	        scanner.close();
	    

	}
	 private static void displayMenu() {
	        System.out.println(".... MENU ....");
	        System.out.println("1.Add new booking");
	        System.out.println("2.Remove booking");
	        System.out.println("3.Display all bookings (Sorted by Date)");
	        System.out.println("4.Display Booking Summary (Total & By Type)");
	        System.out.println("5.Save Bookings to File");
	        System.out.println("6.Exit");
	        System.out.print("Enter your choice: ");
	    }

	    private static void addBooking() {
	    	Scanner scanner = new Scanner(System.in);
	        System.out.println("--- ADD NEW BOOKING ---");
	        System.out.print("Enter Customer Name: ");
	        String name = scanner.nextLine();
	        
	        System.out.print("Enter Vehicle Number (int): ");
	        String vehicleNoStr = scanner.nextLine();
	        
	        System.out.print("Enter Service Type (REGULAR, REPAIR, CLEANING): ");
	        String typeStr = scanner.nextLine().toUpperCase();
	        
	        System.out.print("Enter Service Date (DD-MM-YYYY): ");
	        String dateStr = scanner.nextLine();

	        try {
	            int vehicleNo = Integer.parseInt(vehicleNoStr);
	            ServiceType serviceType = ServiceType.valueOf(typeStr);
	            
	            manager.addBooking(name, vehicleNo, serviceType, dateStr);
	            
	        } catch (NumberFormatException e) {
	            System.err.println(" Error: Vehicle Number must be an integer.");
	        } catch (IllegalArgumentException e) {
	            System.err.println(" Error: Invalid Service Type provided. Must be REGULAR, REPAIR, or CLEANING.");
	        } catch (InvalidInputException e) {
	            System.err.println(" Error: " + e.getMessage());
	        }
	    }

	    private static void removeBooking() {
	        System.out.println("\n--- REMOVE BOOKING ---");
	        System.out.print("Enter Booking ID to remove: ");
	        try {
	        	Scanner scanner = new Scanner(System.in);
	            int id = Integer.parseInt(scanner.nextLine());
	            manager.removeBooking(id);
	        } catch (NumberFormatException e) {
	            System.err.println(" Error: Booking ID must be an integer.");
	        } catch (BookingNotFoundException e) {
	            System.err.println(" Error: " + e.getMessage());
	        }
	    }

}
