package be.groffier.models;

public class Treasurer extends Person{
	
	public void sendReminderLetter() {
		System.out.println("sendReminderLetter called.");
	}
	
	public void payDriver() {
		System.out.println("payDriver called.");
	}
	
	public void claimFee() {
		System.out.println("claimFee called.");
	}

}
