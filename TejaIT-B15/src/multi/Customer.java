package multi;

public class Customer {
	int bankbal=0;
	public synchronized void  Withdraw(int WithdrawAmount) throws InterruptedException {
		System.out.println("customer came to withdraw amount...");
		if(bankbal<WithdrawAmount) {
			System.out.println("sorry sir we dont have enough ammount please wait...");
			wait();
		}
		System.out.println("customer withdarw ammount is successfully..");
		bankbal= bankbal-WithdrawAmount;
		
	}
	public  synchronized void Deposit(int DepositAmount) {
		System.out.println("customer came to deposit amount...");
		bankbal= bankbal+DepositAmount;
		System.out.println("customer deposit suuccessfully....");
		System.out.println("notifying........");
		notify();
		
	}
	
}
