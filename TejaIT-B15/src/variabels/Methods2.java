package variabels;

public class Methods2 {
	public int mobileprice () {
		System.out.println("mobile method called");
		return 123;
	}
	public int electctronicsPrice() {
		System.out.println("electronics method called");
		return 2000;
	}
	public double amount() {
		System.out.println("amount method called");
		return 1000.0;
	}
	public float miles() {
		System.out.println("miles method called");
		return 1.24f;
	}
	 public String productname() {
		System.out.println("product method called");
		return "Iphone";
	}
	 
	 public void something() {
		 
	 }
	public static void main(String[]args) {
		Methods2 m2= new Methods2();
		int mobileprice= m2.mobileprice();
		int electronicsPrice= m2.electctronicsPrice();
		double amount = m2.amount();
		float miles= m2.miles();
		String productname= m2.productname();
		m2.something();
		System.out.println(m2.mobileprice());
		System.out.println(m2.electctronicsPrice());
		System.out.println(m2.amount());
		System.out.println(m2.miles());
		System.out.println(m2.productname());
	}
	

}
