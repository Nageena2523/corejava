package oops;

public class Employee2 {
	public Employee2 () {
		System.out.println("constructer");
	}
	public Employee2(int id) {
		System.out.println("int arg constructer id::"+id);
	}
	public Employee2(int id,String name) {
		System.out.println("multiple args constructer::"+id+"naame"+name);
	}
	public static void main(String[] args) {
		Employee2 e2= new Employee2();
		Employee2 e4= new Employee2(13);
		Employee2 e5= new Employee2(15,"nageena");
	}

}
