package methods;

public class Shopping {
	int total;
	int billWithTax;
	int WithGST;
	public int mobile() {
		int realme= 10000;
		int samsung= 12000;
		 total= realme+samsung;
		 billWithTax= tax(total);
		  WithGST=GST(billWithTax);
		  return WithGST;
	}
	public int electronics() {
		int tv= 10000;
		int laptop= 10000;
		total = tv+laptop;
		WithGST= GST(billWithTax);
		  return   WithGST;
	}
	public int furniture() {
		int sofa= 10000;
		int chairs= 10000;
		total = sofa+chairs;
		WithGST= GST(billWithTax);
		  return   WithGST;
	}
	
	public int tax(int bill) {
		int WithTax= bill+1000;
		return WithTax;
		
	}
	public int GST(int bill) {
		int WithGST= bill+10;
		return WithGST;
	}
	public void totalBill() {
		int mobileBill=mobile();
		System.out.println("mobileBill::"+mobileBill);
		int electronicsBill= electronics();
		System.out.println("electronicsBill::"+electronicsBill);
		int furnitureBill= furniture();
		
		System.out.println("furnitureBill::"+furnitureBill);
		
		int finaltotalBill= mobileBill+electronicsBill+ furnitureBill;
		System.out.println("finalBill::" +finaltotalBill);
	}
public static void main(String[]args) {
	Shopping s1= new Shopping();
	s1.totalBill();
}

}
