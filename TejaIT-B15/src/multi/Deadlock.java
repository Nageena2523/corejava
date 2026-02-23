package multi;

import java.util.concurrent.RunnableFuture;

public class Deadlock {
	public static void main(String[] args) {
		String lock1="nageena";
		String lock2= "subhani";
		Thread t1= new Thread(new Runnable() {
			
			@Override
			public void run() {
				    synchronized (lock1) {
					System.out.println("t1 thread aquired "+lock1);
					synchronized (lock2) {
					System.out.println("t1 thread auired "+lock2);
					}
				}
				
			}
		});
		t1.start();
   Thread t2= new Thread(new Runnable() {
			
			@Override
			public void run() {
				    synchronized (lock1) {
					System.out.println("t2 thread aquired "+lock2);
					synchronized (lock2) {
					System.out.println("t2 thread aquired "+lock1);
					}
				}
				
			}
		});
t2.start();
		
		
	}

}
