package variabels;

public class VariabelsTypes {
	String name = "Teja IT"; // instance variables
	static double amt=55000;//static variable
	
	public static void main(String[]args) {
		int id=10;                     //local variable
		System.out.println(id);
		VariabelsTypes vt1= new VariabelsTypes();
		System.out.println(vt1.name);//
		Product p1 =new Product();
		System.out.println(p1.name);
		System.out.println(amt);
	
		
	}

}
