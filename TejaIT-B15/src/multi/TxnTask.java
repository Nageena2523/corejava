package multi;

public class TxnTask  extends Thread{
	int transactionId;

	public TxnTask(int taransactionId) {
		super();
		this.transactionId = taransactionId;
	}
	@Override
	public void run() {
		System.out.println("Transaction id ::"+transactionId+" is proccessing:: " +"by::"+Thread.currentThread().getName());
		
		
	}
	public static void main(String[] args) {
		TxnTask tx1= new TxnTask(101);
		Thread t1= new Thread(tx1);
		Thread t2= new Thread(new TxnTask(102));
		Thread t3= new Thread(new TxnTask(103));
		Thread t4= new Thread(new TxnTask(104));
		Thread t5= new Thread(new TxnTask(105));
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();
		
		
	}
	

}
