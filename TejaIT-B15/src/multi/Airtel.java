package multi;

public class Airtel  extends Thread {   // extends with thread class
	// multi threading
	
	
	// ovverride the run method
	@Override
	public void run() {
		System.out.println("run method");
	}
	
	public static void main(String[] args) {
		Airtel a1= new Airtel(); // we have create object of our custom class
		
		//a1.run();
		Thread t1= new Thread(a1); // we have to create Thread class object
		// we are passed our custom object refference into thread object.
		t1.start();  // to start the thread we are used start () method from thread class
		// then thread will start and calls the run ();
	}
	

}
