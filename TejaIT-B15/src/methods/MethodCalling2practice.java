package methods;

public class MethodCalling2practice {
	

	    public int mobiles() {
	        int realme = 12000;
	        int samsung = 10000;

	        int total = realme + samsung;
	        System.out.println("Total amount of mobiles :: " + total);

	        int gst = gst("mobiles", total);
	        System.out.println("GST amount of mobiles :: " + gst);

	        int totalwithgst = total + gst;
	        System.out.println("Total with GST :: " + totalwithgst);
	        int discount= 1000;
	        totalwithgst = total + gst-discount;
	        System.out.println("total mobile bill after discount::" +totalwithgst);
	        

	        return totalwithgst;
	    }

	    public int gst(String catg, int bill) {
	        int gst = (bill * 15) / 100;
	        return gst;
	    }

	    public int toys() {
	        int teddyBear = 200;
	        int frame = 100;

	        int total = teddyBear + frame;
	        System.out.println("Total amount of toys :: " + total);

	        int gst = gst("toys", total);
	        System.out.println("GST amount of toys :: " + gst);

	        int totalwithgst = total + gst;
	        System.out.println("Total with GST :: " + totalwithgst); 
	        int discount= 100;
	        totalwithgst = total + gst-discount;
	        System.out.println("total mobile bill after discount::" +totalwithgst);
	        
	        

	        return totalwithgst;
	    }

	    public void totalbill() {
	        int mobilebill = mobiles();
	        int toysbill = toys();
	        int total= mobilebill+toysbill;
	        System.out.println("Finalbill :: " + total);
	        
	        
	    }

	   
	   
	    	

	    public static void main(String[] args) {
	        MethodCalling2practice mc = new MethodCalling2practice();
	       
	        mc.totalbill();
	        
	    }
	}
	
