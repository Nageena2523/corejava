package oops;

public  abstract class NSE {
	// data implemtation only in the child class
	//hides the un necessary data, show  the necessary data
	//normal methods - implementation
	public void StockInfo() {
		System.out.println("infosys,tcs,hindalco,zomato,bajaj,jio,mrf,nestle");
	}
	public void IPO() {
		System.out.println( "flipkart,blinkit,amazon");
	}
	public void holidays() {
		System.out.println("aug15,dec25,may1");
	}
	// abstract method - data hiding
	public abstract void brokeragecharges();
	
	
	{
		System.out.println("instance block");  // we can create instance and static blocks in asbsract class
	}
	static{
		System.out.println("satatic block");
	}
	
	public NSE() {
		System.out.println("constructer");// we can create constructer in abstaract class
	}
	public static void main(String[] args) {
	//	NSE n= new NSE();            // we cannot create object for abstrsct class
	}

}
