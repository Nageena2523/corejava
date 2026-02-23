package Practice;

public  class childclass  extends parentclass{
	int accnumber= 1234;
	@Override
	
	public void car() {
		System.out.println("parent car");
	}
	
	
	
	public void bike() {
		System.out.println("child bike");
	}
	public static void main(String[] args) {
		
		 childclass c= new  childclass();
		 System.out.println(c.accnumber);
		  c.loans();
		  c.deposit();
		  c.withdraw();
		  System.out.println("========");
		 
		  
		//  parentclass p= new parentclass();
		 // c.bike();   //parent obj cannot access child data
		  
		  
		  
		  
		  System.out.println("=============");    
		  parentclass p= new childclass();
		  p.car();
		//  p.bike();
		  
	}

}
