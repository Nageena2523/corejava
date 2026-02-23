package oops;

public class Empyloyee4 {
	int id;
	String name;
	long salary;
	public Empyloyee4 () {
		System.out.println("zero parameter");
		
	}
	public Empyloyee4(int id ,String name,long salary) {
	this.id= id;
	this.name= name;
	this .salary= salary;
	}
	public static void main(String[] args) {
		Empyloyee4 e4= new Empyloyee4();
		System.out.println(e4.id+""+e4.name+""+e4.salary);
		Empyloyee4 e5= new Empyloyee4(12,"nageena",1200L);
		System.out.println(e5.id+""+e5.name+""+e5.salary);
	}

}
