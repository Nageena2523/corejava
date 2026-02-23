package oops;

public class Hdfcbank extends Cred {
	@Override
	public void loans() {
		System.out.println("loans proccess by hdfc bank");
		
	}
	@Override
	public void cards() {
		System.out.println("cards proccess by hdfc");
	}
	@Override
	public void upi() {
		System.out.println("upi proccess by hdfc");
		
	}
	public void cheque() {
		System.out.println("cheque proccess by hdfc");
	}
	public static void main(String[]args) {
		Hdfcbank hdfc= new Hdfcbank();
		hdfc.loans();
		hdfc.cards();
		hdfc.upi();
		hdfc.cheque();
		hdfc.cibilscore();
		hdfc.paymentproccess();
	}

}
