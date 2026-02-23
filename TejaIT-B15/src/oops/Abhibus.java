package oops;

public class Abhibus  implements Phonepe{
	// classes allows to  write normal methods 
	
	@Override
	public void ticketbooking() {
		String name= "nageena";
		String from= "guntur";
		String to= "hyderabad";
	  int ticketprice= 1000;
	  System.out.println("name::"+name);
	  System.out.println("from::"+from);
	  System.out.println("to::"+to);
	  System.out.println("ticketprice::"+ticketprice);
	}
	public static void main(String[] args) {
		Abhibus ab= new Abhibus();
		System.out.println(id);
		ab.ticketbooking();
		
	}
	

}
