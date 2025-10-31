package be.groffier.models;

import java.util.List;

public class Vehicle {
	private int seatNumber;
	private int bikeSpotNumber;
	
	private List<Bike> bikes;
	private Member driver;
	private List<Member> passengers;
	private List<Ride> rides;
	
	public void addPassenger() {
		System.out.println("addPassenger called.");
	}

	public void addBike() {
		System.out.println("addBike called.");
	}

}
