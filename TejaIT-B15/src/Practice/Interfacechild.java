package Practice;

public class Interfacechild  implements Interface1  {
	
	
	public void n1 (){
		System.out.println("n1 method ");
		String name= "nageena";
		int id = 1234;
		int amt= 1000;
		String ifsc= "asdd23";
		System.out.println("name::"+name);
		System.out.println("id"+id);
		System.out.println("amt::"+amt);
		System.out.println("ifce"+ifsc);
		
	}
	public static void main(String[] args) {
		
		Interfacechild ic= new Interfacechild();
		ic.n1();
		System.out.println(id);
		System.out.println(name);
		System.out.println(amt);
	}
	@Override
	public void s1() {
		// TODO Auto-generated method stub
		
	}
	
	

}
