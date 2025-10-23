package com.vehicleService;

import java.util.Date;

public abstract class Booking {
	
    static int BOOKING_COUNT = 100; // for generating auto-booking id starting from 100
    private int booking_Id;
    private String customerName;
    private int vehicleNo;
    private ServiceType serviceType;
    private Date serviceDate;
    
   
    protected double serviceCost; 
    
    public Booking(String customerName, int vehicleNo, ServiceType serviceType, Date serviceDate) {
        this.booking_Id = BOOKING_COUNT++; // Auto-incrementing  and assigning ID
        this.customerName = customerName;
        this.vehicleNo = vehicleNo;
        this.serviceType = serviceType;
        this.serviceDate = serviceDate;
    }
    
    
    //Getters and Setters
    public int getBooking_Id() {
		return booking_Id;
	}
	public void setBooking_Id(int booking_Id) {
		this.booking_Id = booking_Id;
	}
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public int getVehicleNo() {
		return vehicleNo;
	}


	public void setVehicleNo(int vehicleNo) {
		this.vehicleNo = vehicleNo;
	}

	public ServiceType getServiceType() {
		return serviceType;
	}



	public void setServiceType(ServiceType serviceType) {
		this.serviceType = serviceType;
	}



	public Date getServiceDate() {
		return serviceDate;
	}

	public void setServiceDate(Date serviceDate) {
		this.serviceDate = serviceDate;
	}

	public double getServiceCost() {
		return serviceCost;
	}

	public void setServiceCost(double serviceCost) {
		this.serviceCost = serviceCost;
	}
	//Abstract method 
    public abstract void calculateServiceCost();
     
    
    
    
    @Override
	public String toString() {
		return "Booking [booking_Id=" + booking_Id + ", customerName=" + customerName + ", vehicleNo=" + vehicleNo
				+ ", serviceType=" + serviceType + ", serviceDate=" + serviceDate + ", serviceCost=" + serviceCost
				+ "]";
	}
		

	
	
	
}



