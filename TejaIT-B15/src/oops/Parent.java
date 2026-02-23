package oops;

public class Parent {
	
	public void m1(int id) {
		System.out.println("parent method ::");
	}
	public void m2( ) {
		System.out.println("parent method::");
	}
	public static void main(String[]args) {
		Parent p= new Parent();
		p.m1(16);
		p.m2();
		
	}

}
