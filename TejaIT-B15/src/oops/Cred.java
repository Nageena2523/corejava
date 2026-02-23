package oops;

public class Cred extends Billdesk {
	
	
	public void loans() {
		System.out.println("loans process by cred..");
	}
	
	
	public void cards() {
		System.out.println("cards process by cred..");
		
	}
	
	public void upi() {
		System.out.println("upi proccess by cred");
	}
	public void cibilscore() {
		System.out.println("cbilscore proccess by cred");
	
	  
	}
	public static void main(String[]args) {
		Cred c= new Cred();
		c.loans();
		c.cards();
		c.upi();
		c.cibilscore();
		c.paymentproccess();
		
	}

}
