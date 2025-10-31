package be.groffier.models;

import java.util.List;

public class Member extends Person{
	private double balance;
	
	private List<Category> categories;
	private List<Inscription> inscriptions;
	private List<Bike> bikes;
	private Vehicle ownedVehicle;
	private List<Vehicle> vehicles;		//J'ai pas compris cette partie, 
										//le membre a une liste de véhicules dans 
										//lesquels il est passager?
	
	public void calculateBalance() {
		System.out.println("calculateBalance called.");
	}
	
	public void checkBalance() {
		System.out.println("checkBalance called.");
	}


}
