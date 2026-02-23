package Practice;

public   abstract class NS {
	public void a1() {   // it allows normal methoda
		String name= "nageena";
		System.out.println("name"+name);
	}
public   abstract void b1();  //it allows abstract methods
             
{
	System.out.println("instance block");

	
	
}
   public NS() {     // create constructer for the abstract class
	System.out.println("constructer");
	
}
public static void main(String[] args) {
	//NS n= new NS(); wecant create object
	
}
	

}
