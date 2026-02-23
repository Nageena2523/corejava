package multi;

public class ATM {
	
	 volatile boolean mainatananceMode=false;       //true
	public void transactionProcess() {
		System.out.println("customer came to transaction proccess...");
		
		while(!mainatananceMode) {
			//tarnsactions proccess is going on....
			//System.out.println("while loop is running");
		}
		System.out.println("ATM is stopped for maintanance");
	}
	public void maintanance() {
		System.out.println("ADMIN changing mainance mode..");
		 mainatananceMode= true;
	}
public static void main(String[] args) throws InterruptedException {
	ATM atm= new ATM();
	Thread atmTansaction= new Thread(new Runnable() {
		
		@Override
		public void run() {
			atm.transactionProcess();
			
			
			
		}
	});
	atmTansaction.start();
	Thread.sleep(4000);
	atm.maintanance();
	
}
}
