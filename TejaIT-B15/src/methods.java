
public class methods {
	public void a1(int id) {                // method with parameter
		System.out.println(" a1 method");
	}
	public void b1() {                    // method without parameter
		System.err.println("b1 method");
	}
	public void b( String name) {    // with parameter without reurn value
		System.out.println("name is");
	}
	public int multiply(int a, int b) { //  with parameter return value
		int prod= a*b;
		System.out.println(prod);
		return prod;
	
	}
	public  int c1() {                    // without parameter with return value
		int c1=10;
		return c1;
		
	}
	   public void d1() {                // without parameter without return value
		   System.out.println("d1 method");
	   }
	public static void main(String[] args) {
		methods met= new methods ();
		met.a1(20);
		met.b1();
		met.b("nageena");
	    met.multiply(10, 20);
	    met.c1();
	   
		
	}

}
