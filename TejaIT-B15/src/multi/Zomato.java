package multi;

public class Zomato extends Thread {      
	// running -execution of  run method
	
	@Override
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("Thread ID::"+Thread.currentThread().getId());
			try {
				Thread.sleep(4000);                 // waiting state 
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
		// dead --- completion of run method execution
	}

	public static void main(String[] args) {
		Zomato z1= new Zomato();
		Thread t1= new Thread(z1);  // born or new -creating thread object
		t1.start();                // runnable -starting a thread
	}
}
