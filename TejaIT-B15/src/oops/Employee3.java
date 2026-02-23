package oops;

public class Employee3 {
	int id;    // 0
	String name;//null
	long salary;//0
	public  Employee3() {
		System.out.println("zero ag constructer");
	}
	public  Employee3 ( int empid) {
		id = empid;//
		System.out.println("int arg constructer"+empid);
	
	public  Employee3( int empid, String empname) {
		id= empid;
		name= empname;
		System.out.println("int and String argument constructger");
	}
	public Employee3(int empid,String empname ,long empsalary) {
		id= empid;
		name= empname;
		salary= empsalary;
		System.out.println("int and string salary argument constructer");
	}
	public static void main(String []args) {
		Employee3 e3= new Employee3 ();
		System.out.println(e3.id+" "+e3.name+" "+e3.salary);
		Employee3 e4= new Employee3 (15);
		System.out.println(e4.id+" "+e4.name+""+e4.salary);
		Employee3  e5= new Employee3 (20,"nageena");
		System.out.println(e5.id+""+e5.name+""+e5.salary);
		
		Employee3 e6=new Employee3(0, null, 0);
		
		
		
	}
	

}
