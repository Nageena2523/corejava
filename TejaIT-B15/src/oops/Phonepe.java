package oops;

public interface Phonepe {
	// interface allows only abstract methods
	// hiding the data 
	//data implementation only normal methods
	public static final int id= 10;()        //defualt variables static
	
	
	public Phonepe() {
		// we can,t create constructor
	}
	{
		//we can,t create instance block
	}
	 static {
		//we can't create static block
	}
	
	public void ticketbooking();// declarartion -abstract method
	public static void main(String[] args) {
           Phonepe ph= new Phonepe();  // we can,t create object
	}
}
