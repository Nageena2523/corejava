package methods;

public class MethodCalling2 {
	int totalbill;
	int gst;
	int sgst;
	public int mobiles() {
		int realme =12000;
		int samsung =10000;
		
		 int total= realme+samsung;
		 System.out.println("total amount of Mobiles::" +total);
		 int gst= gst("mobiles",total);
		 System.out.println("gst amount of mobiles::"+total);
		 int totalwithgst= total+gst;
		 System.out.println("total with gst::"+totalwithgst);
		 System.out.println("cgst amount of mobiles::"+total);
		 System.out.println("sgst amount of mobiles::"+total);
		 int discount = 300;
	     int totalWithGst = total + gst - discount;
	     System.out.println("Total mobilesbill after discount :: " + totalWithGst);

		 
		 return totalwithgst;
		 
	}
	public int toys() {
		int teaddybear= 200;
		int frame = 100;
		int total= teaddybear+frame;
		System.out.println("total amount of toys::" +total);
		int gst= gst("toys" ,total);
		System.out.println("gst amount of toys::"+total);
		int totalwithgst= total+gst;
		 System.out.println("total with gst::"+totalwithgst);
		 System.out.println("cgst amount of toys::"+total);
		 System.out.println("sgst amount of toys::"+total);
		 int discount = 100;
	     int totalWithGst = total + gst - discount;
	     System.out.println("Total toysbill after discount :: " + totalWithGst);

		 
		 
		 
		 return  totalwithgst;
		
		
	}
     			
			
		
      
	
	
	public int gst( String catg ,int bill) {
		if(catg.equals("mobiles")) {
		
			int sgstamount= (bill*15)/100;
			
			int cgstamt= (bill*15)/100;
			int gstamount=sgstamount+cgstamt;
			
			return gst;
		
		}else if(catg.equals("toys")){
			
		  
			
			int sgstamount= (bill*15)/100;
			
			int cgstamount= (bill*15)/100;
			
			int gstamount= sgstamount+cgstamount;
			
			return gst;
			
		}else {
			
		}
		return gst;
	}
	public void totalmobilebill() {
		int mobilebill= mobiles();
	}
	
	public void totaltoysbill() {
		int toysbill= toys();
	}
	public static void main(String[]args) {
		MethodCalling2 mc= new MethodCalling2();
		mc.totalmobilebill();
		mc.totaltoysbill();
		
		
		
	}
	

}
