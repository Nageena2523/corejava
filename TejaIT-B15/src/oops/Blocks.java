package oops;

public class Blocks {
	
	
	{                   // instance block
		System.out.println("instance block");
	}
	 static{            // static block
		 System.out.println("static block");
		
	}
	
	
	public Blocks() {       // constructor
		System.out.println("constructer..");
	}
	public void m1() {       // instance method
		System.out.println("instance method..");
	}
	public static void main(String[] args) {
		Blocks b= new Blocks();             // instance block && constructor
		b.m1();
		
	}

}
