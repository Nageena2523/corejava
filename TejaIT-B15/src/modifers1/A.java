package modifers1;

import modifiers2.C;
import modifiers2.D;

  public class A  extends C{
	
	protected  int id;
	 protected void am1() {
		System.out.println("A class m1 method");
	}
	public static void main (String[]args) {
		
		A a = new A();
		System.out.println("a.id");
		a.am1();
		System.out.println(a.id);
		a.cm1();
		B b= new B();
		System.out.println( "B .id");
		b.bm1();
		C c= new C();
		System.out.println("c.id");
		c.cm1();
		D.d= new D();
		System.out.println("D.id");
		d.dm1();
		
	}

}
