package methods;

public class MethodCalling1 {
	int total;// declaration
	int totalval= 123;// initialization
	public int mobiles() {
		int realme= 1000;
		int samsung =1000;
		total= realme+samsung;
		return total;
	}
	public int electronics() {
		int tv= 1000;
		int laptop= 10000;
		total = tv+laptop;
		return  total;
	}
	public int furniture() {
		int sofa= 1000;
		int chairs= 500;
		total= sofa +chairs;
		return total;
	}
	public void totalBill() {
		int mobileBill= mobiles();
		int electronicsbill=electronics();
		
		int furniturebill=furniture();
		int totalBill= mobileBill+electronicsbill+furniturebill;
		System.out.println(totalBill);
	}
	public static void main (String[]args) {
		 MethodCalling1 mc= new  MethodCalling1();
		 mc.totalBill();
		
	}

}
