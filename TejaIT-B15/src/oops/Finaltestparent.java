package oops;
// final keyword doesnt extends clasesses
//final keyword doest initialiazation
//final keyword doesnt method override 
public class final Finaltestparent {
	 final int id =10;
	
	 final public void m1() {
		System.out.println("parent m1 method");
	}
	public void m2() {
		 final int id =15;
		System.out.println(id );
	}

}
