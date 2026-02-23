package variabels;

public class Lulumall {
	public int mobiles() {
		int realme =12000;
		int iphone =10000;
		int total = realme+iphone;
		return total;
	}
	public  int appliances() {
		int fridge=10000;
		int ac = 10000;
		int total = fridge+ac;
		return total;
	
	}
	   public int electronics(){
		int tv =10000;
		int laptop= 20000;
		int total = tv+laptop;
		return total;
		
	}
	   public int furnitures() {
		   int sofa =10000;
		   int chair= 1000;
		   int total= sofa+chair;
		   return total;
	   }
	public static void main(String[]args) {
		Lulumall lm =new Lulumall();
		int totalmobilebill= lm.mobiles();
		System.out.println("mobilebill::"+totalmobilebill);
		int totalappliancesbill= lm.appliances();
		System.out.println("appliances::" +totalappliancesbill);
		int totalbill= totalmobilebill+totalappliancesbill;
		System.out.println("totalbill::"+totalbill);
		int totalelectronicsbill=lm.electronics();
		System.out.println("electronicsbill::"+totalelectronicsbill);
		int totalfurnituresbill = lm.furnitures();
		System.out.println("furnituresbill::"+totalfurnituresbill);
		int totalbill1=totalelectronicsbill+totalfurnituresbill;
		System.out.println("totalbill1::"+totalbill1);
		int totalbill2= totalmobilebill+totalfurnituresbill+totalappliancesbill+totalelectronicsbill;
		System.out.println("totalbill2::"+totalbill2);
		
		
	}

}
