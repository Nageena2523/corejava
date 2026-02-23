package methods;

public class Shopping3practice {
	int total;
	int gstBill;
	int totalWithGst;
	public int mobiles() {
		int realme = 12000;
		int samsung = 10000;
		 total = realme + samsung;
		 gstBill = gst("mobiles", total);
		 totalWithGst = total + gstBill;
		return totalWithGst;
	}

	public int fashoin() {
		int shirt = 200;
		int saree = 1000;
		total = shirt + saree;
		gstBill = gst("fashoin", total);
		totalWithGst = total + gstBill;
		return totalWithGst;
	}

	public int electronics() {
		int tv = 10000;
		int laptop = 12000;
		total = tv + laptop;
		gstBill = gst("electronics", total);
		totalWithGst = total + gstBill;
		return totalWithGst;

	}

	public int toys() {
		int car = 500;
		int teddybear = 500;
		total = car + teddybear;
		gstBill = gst("toys", total);
		totalWithGst = total + gstBill;
		return totalWithGst;

	}

	public int gst(String catg, int bill) { // based catg
		int gstAmt = 0;
		if (catg.equals("mobiles")) {
			gstAmt = (bill * 10) / 100;

		} else if (catg.equals("electronics")) {
			gstAmt = (bill * 15) / 100;

		} else if (catg.equals("toys"))
			gstAmt = (bill * 20) / 100;
		else {
			gstAmt = (bill * 18) / 100;
			return gstAmt;
		}
		return gstAmt;
	}
	public int discount(int totalBill) {
		int discount=0;
		if(totalBill>5000 && totalBill<10000) {
			discount=(totalBill*5)/100;
		}else if((totalBill>10000 && totalBill<50000)){
			discount=(totalBill*10)/100;
		}else if ((totalBill>50000 && totalBill<75000)) {
			discount=(totalBill*15)/100;
		}else if ((totalBill>75000&& totalBill<100000)){
			discount=(totalBill*20)/100;
		}else {
			discount=(totalBill*2)/100;
		}
		return discount;
	}

	public void totalBill() {
		int mobilebill = mobiles();
		System.out.println("mobilebill::" + mobilebill);
		int fashionbill = fashoin();
		System.out.println("fashionbill::" + fashionbill);
		int electronicbill = electronics();
		System.out.println("electronicbill::" + electronicbill);
		int toysbill = toys();
		System.out.println("toysbill::" + toysbill);
		int finalbill = mobilebill+fashionbill+ electronicbill+toysbill;
		System.out.println("finalbill::"+finalbill);
		int totaldiscount= discount(finalbill);
		System.out.println("discount"+totaldiscount);
		int totalWithGst= finalbill-totaldiscount;
		System.out.println("totalbill after discount::" +finalbill);
				
		
	}

	public static void main(String[] args) {
		Shopping3practice sp3 = new Shopping3practice();
		sp3.totalBill();

	}

}


}
