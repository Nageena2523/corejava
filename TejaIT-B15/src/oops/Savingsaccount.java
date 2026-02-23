package oops;
// hybrid inheritance -- single+ multiple inheritance
public class Savingsaccount extends  Accounts implements ATMservice,Onlineservice {
	
	public void  accountType() {
		System.out.println("savings account");

	
	

	}
	@Override
	public void withdraw() {
		System.out.println("amount withdraw using Atm service");
	}

		
	
	@Override
	public void fundtransfer() {
		System.out.println("funds transferring usig online service");
		
	}
	public static void main(String[] args) {
		Savingsaccount sv= new Savingsaccount();
		sv.accountType();
		sv.dispute();
		sv.withdraw();
		sv.fundtransfer();
	
		
		
	}

}
