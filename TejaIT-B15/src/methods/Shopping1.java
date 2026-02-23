package methods;

public class Shopping1 {
	public int mobiles() {
		int realme= 10000;
		int Iphone= 12000;
		int total= realme+Iphone;
		return total;
	}
	public void totalbill() {
		int mobilebill= mobiles();
		System.out.println("mobilebill::"+mobilebill);
	}
	public static void main(String[]args) {
		Shopping1 sp1= new Shopping1();
		sp1.totalbill();
		
	}
	

}
