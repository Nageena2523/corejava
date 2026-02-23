package oops;

public class Deliverypartner {
	public void acceptOrder() {
		System.out.println("order accepted by restuarant..");
	}
	public void Picuporder() {
		System.out.println("pickuop order from restuarent..");
	}
	public void Deliverorder() {
		System.out.println("deliver order by  deliverypartner..");
		
	}
	public static void main(String[]args) {
		Deliverypartner dpg= new Deliverypartner();
		dpg.acceptOrder();
		dpg.Picuporder();
		dpg.Deliverorder();
		
	}

}
