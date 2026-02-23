package oops;

public class Bikedeliverypartner extends Deliverypartner {
	
	public void wearhelmet() {
		System.out.println("wearhelmet by bike deliverypartner...");
	}
	public void Deliverorder() {
		System.out.println("deliver order by bike deliver parner...");
	}
	public static void main(String[]args) {
		
	
	Bikedeliverypartner bdp= new Bikedeliverypartner();
	bdp. wearhelmet();
	bdp.Deliverorder();
	bdp.acceptOrder();
	bdp.Picuporder();
	}
	
	

}
