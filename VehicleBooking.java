package com.vehicleService;

import java.util.Date;

public class VehicleBooking extends Booking {

    public VehicleBooking(String customerName, int vehicleNo, ServiceType serviceType, Date serviceDate) {
        super(customerName, vehicleNo, serviceType, serviceDate);
        calculateServiceCost(); // Calculate cost upon creation
    }

    // Implementation of the abstract method
    @Override
    public void calculateServiceCost() {
        // Simple cost calculation logic based on ServiceType
        switch (getServiceType()) {
            case REGULAR:
                this.serviceCost = 150.00;
                break;
            case REPAIR:
                // Base repair cost + a variable amount (simulated)
                this.serviceCost = 250.00 + (Math.random() * 100); 
                break;
            case CLEANING:
                this.serviceCost = 75.00;
                break;
            default:
                this.serviceCost = 0.00;
        }
    }
    
    // Override toString to include the calculated cost
    @Override
    public String toString() {
        return super.toString(); 
    }
}