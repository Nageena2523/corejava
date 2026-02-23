package multi;

public class CustomerImpl {
	public static void main(String[] args) {
		Customer c1= new Customer();
		// withdraw thread-1
		Thread t1= new Thread(new Runnable() {       

			@Override
			public void run() {
				try {
					c1.Withdraw(15000);
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				}
				
			}
			
		});
		t1.start();
		// deposit thread
		Thread t2= new Thread(new Runnable() {   

			@Override
			public void run() {
				c1.Deposit(20000);
				
			}
			
		});
		t2.start();
		
	}

}

