package oops;

public class Cycledeliverypartner extends Deliverypartner  {
	
	
	public void ecofriendly() {
		System.out.println("cycle deliverypartner by ecofriendly ...");
	}
	public void Deliverorder() {
		System.out.println("Deliverorder by Cycledeliverypartner..");
	}
	public static void main(String[]args) {
		Cycledeliverypartner cdp= new Cycledeliverypartner ();
		cdp.ecofriendly();
		cdp. Deliverorder();
		cdp.acceptOrder();
		cdp.Picuporder();
		
	}

}
