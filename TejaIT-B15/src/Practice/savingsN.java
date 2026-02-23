package Practice;

public class savingsN extends Multiplechild implements ATMs,onlinetrans {
	public void  accountType() {
		System.out.println("savings account");

	
	

	}
	
	public void withdraw() {
		System.out.println("amount withdraw using Atm service");
	}

		
	

	public void fundtransfer() {
		System.out.println("funds transferring usig online service");
	}
		
		
	public static void main (String[]args) {
		savingsN sn= new savingsN();
		sn.cash();
		sn.gold();
		
		
	}
		

}
