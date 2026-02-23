package oops;

public class Payment {
	// cash payment
	public void pay(String Paymenttype, int amt) {
		System.out.println("Paymenttype::"+Paymenttype+"amt::"+amt);
	}
	// card payment
	public void pay(String Paymenttype,int amt,Long cardnum) {
		System.out.println("Paymenttype::"+Paymenttype+"amt::"+amt+"cardnum::"+cardnum);
	}
	// upi payment
	public void pay(String Paymenttype,int amt,String upiId) {
		System.out.println("Paymenttype::"+Paymenttype+"amt::"+amt+"upiId::"+upiId);
	}
	public static void main(String[]args) {
		Payment p= new Payment();
		p.pay("cash", 200);
		p.pay("card payment",500, 12345L);
		p.pay("upi", 1000, "nageena@abl");
		
	}
	
	

}
