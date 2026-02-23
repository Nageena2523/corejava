package multi;

public class Uber  extends Thread{
	
	@Override
	public void run() {
		data();
	}
	//if u r adding static keyword to synchronized
	//which holds the classes level lock ub only (one lock)
	public  static synchronized void data() {
		for(int i=0;i<10;i++) {
			System.out.println("Thread Id-"+Thread.currentThread().getId());
		}
	}
	//data consistency      
	public static void main(String[] args) {
		 Uber u1= new  Uber();                    // t1     u1 lock
		 Thread t1= new  Thread (u1);
		 t1.start();             
		 Thread t2= new  Thread (u1);             //t2        u1 lock
		 t2.start();
		 
		 Uber u2= new Uber();
		 Thread t3= new  Thread (u2);             //t3    u2 lock
		 t3.start();
		 Thread t4= new Thread (u2);             // t4  u2 lock
		 t4.start();
	}

}
