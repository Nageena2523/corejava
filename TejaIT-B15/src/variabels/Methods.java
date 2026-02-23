package variabels;

public class Methods {
	
	
	public int mobile() {
	System.out.println("mobile method");
	return 123;
	}
	public int amount() {
		System.out.println("amount method called");
		return 100000;
		
	}
	public static void main(String[]args) {
		Methods m= new Methods();
		 System.out.println(m.mobile());
		 int salaryamount =m.amount();
		 System.out.println(m.amount());
		 int salaryamountwithBonus= salaryamount+500;
		 System.out.println(salaryamountwithBonus);
		 
		 
	}
	

}
