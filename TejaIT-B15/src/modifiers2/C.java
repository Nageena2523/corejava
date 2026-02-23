package modifiers2;

public class C {
	
	int id;
	protected void cm1() {
		System.out.println("id");
	}
	public static void main(String[]args) {
		C c= new C();
		c.cm1();
	}

}
