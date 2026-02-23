package Practice;

public  class parentclass extends grandparent {
	String name= "nageena";
	
	public void loans() {
	System.out.println("laons amount is");	
	}
	public void withdraw() {
		System.out.println("withdraw ammount");
	}
	public void deposit() {
		System.out.println("deposit amount");
	}
	
	public void car() {
		System.out.println("parent car");
	}
	
	
	public static void main(String[] args) {
		parentclass p= new parentclass();
		System.out.println(p.name);
		p.loans();
		p.deposit();
		p.withdraw();
		p.transfer();
		
		
	}
	

}
