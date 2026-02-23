package Practice;

public class BB extends AA {
	@Override
public void m1() {        //final method we cant ovveride
	System.out.println("m1 method");
}
	@Override
public void m2() {       // private methods we cant ovveride
	System.out.println("m2 method");
	
}
	@Override
public void m3() {       // static method we cant ovveride  
	System.out.println("m3 method");
}
	@Override
public void m4() {
	System.out.println("m4 method");
}
}
