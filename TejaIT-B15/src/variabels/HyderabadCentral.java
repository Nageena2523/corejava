package variabels;

public class HyderabadCentral {
	int total=0;
	
	public int mobiles() {
	 int realme= 10000;
	 int Iphone= 20000;
	  total= realme+Iphone;
	  return total;
	}
	public int appliances() {
		int fridge= 20000;
		int ac= 30000;
		total= fridge+ac;
		return total;
	}
	public int electronics() {
		int tv= 10000;
		int laptop= 15000;
		total =tv+laptop;
		return total;
	}
	public int totalbill() {
		return total;
		
	}

	
	public static void main(String[]args) {
		HyderabadCentral hc = new HyderabadCentral();
		
		System.out.println("  mobilebill::"+hc.mobiles());
		System.out.println("appliancesbill::"+hc.appliances());
		System.out.println("electronicsbill::"+hc.electronics());
		int mobilebill=hc.mobiles();
		int appliancebill=hc.appliances();
		int electronicbill= hc. electronics();
		int totalbill=hc.totalbill();
		
		System.out.println("totalbill::"+hc.totalbill());
		
		
		
		
		
		
		
	
		
	}

}
