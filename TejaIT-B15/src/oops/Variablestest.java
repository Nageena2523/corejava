package oops;

public class Variablestest  extends Variabelsparent{
	int id= 10; // instance variables
	public void test() {
		int id =20; // local variables
		System.out.println(id);
		System.out.println(id);
		System.out.println(this.id);
		System.out.println(super.id);
		
		
	}
	public static void main(String[]args) {
		Variablestest vt1= new Variablestest();
		vt1.test();
		
	
	}

}
