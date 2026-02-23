package methods;

public class Methods3 {
	public void m1() {
		System.out.println("zero parameter");
	}
	public void m2(int id) {
		System.out.println("one parameter.. int value:: " +id);
	}
	public void m3 (String name) {
		System.out.println("one parameter.. String value:: " +name);
		
	}
	public void m4 (double amt) {
		System.out.println("one parameter..  double value:: "+amt);
	}
	public void m5(int i,String s) {
		System.out.println("two parameters.. "+i+ " "+s);
	}
	public void m6(int i,String s, double d) {
		System.out.println("three parameters..."+i+ " "+s+" "+d);
		
	}
public static void main(String[]args) {
		Methods3 m3= new Methods3();
		m3.m1();
		m3.m2(10);
		m3.m3("nageena");
		m3.m4(10000);
		m3.m5(10, "your java stop");
		m3.m6(15,"nageena", 10000);
	}
	

}
