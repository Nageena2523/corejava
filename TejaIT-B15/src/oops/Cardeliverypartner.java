package oops;

public class Cardeliverypartner extends Deliverypartner {
	
	public void largeordersupport() {
		System.out.println("largeordersupport by car deliverypartner...");
	}
	public void Deliverorder() {
		System.out.println("deliverorder by car deliverypartner...");
		
	}
	public static void main(String[]args) {
		Cardeliverypartner cdp= new Cardeliverypartner();
		cdp.largeordersupport();
		cdp.Deliverorder();
		cdp.acceptOrder();
		cdp.Picuporder();
		
		
	}

}
