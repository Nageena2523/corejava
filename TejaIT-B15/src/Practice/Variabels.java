package Practice;

public class Variabels extends Superkeyword{
	String name= "nageena";
	int id= 20;              // instance  variable
	static int amt= 100;// static variable
	
	
	public int ABC() {     // instance method
		int id= 10;        // local variables
		this.id= 30;
		System.out.println(super.id);   // if current class instance variable name super class instatnce variable name same use super keyword
        System.out.println(id);
		System.out.println(this.id); // instance variable name and local variable name is same  we have to use this keyword
		return 0;
		
		  
		 
		
	}
	public static String products() { // static method
		return "name";
		
	}
	  
		
	
	
		
	




public static void main (String[]args) {
	
	
	
	 Variabels vb= new  Variabels();  // to access the instance variable you have to create object
	    vb.ABC();
	 System.out.println(amt);
	 System.out.println("nageena");
	 Variabels.products();            // if u you to call the static method by using classname .method name
	 System.out.println("nageena");
	 
	 
	
}
}
