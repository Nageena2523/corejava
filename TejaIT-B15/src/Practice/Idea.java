package Practice;

public class Idea  extends Thread{  // extends with thread class
	//multi threading
	@Override  //ovverride the run method
	public void run() {
		System.out.println("run method ");
	}
	
	public static void main(String[] args) {
		 Idea  i1= new  Idea ();         //  we have to create objecgt for the custom class
		 //i1.run();
		 Thread t1= new Thread(i1);      // we have to create object for the thtead class
// we are passed custom object refference into tread object 
		 // to start thread we are use statrt method ()method from the thread class
		 // thread will start and calls the run method 
		 t1.start();
	}

}
