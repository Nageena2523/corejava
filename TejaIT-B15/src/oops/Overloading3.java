package oops;

public class Overloading3 {
	// if no.of parametres same,then datatypes different
	// no.of parameters same ,data types also same then order should be different
	
	
	public void m1(int id, String name) {
		System.out.println(" id::"+id+ "name"+name);
		
	}
	public void m1(String name, int id) {
		System.out.println("name::"+name+"id"+id);
	}
	public static void main(String[]args) {
		Overloading3 ov3= new Overloading3();
		ov3.m1(10,"nageena");
		ov3.m1("nageena", 15);
		
	}

}
