package oops;

public class AliceBlue extends NSE {

	@Override
	public void brokeragecharges() {
		System.out.println("brokeragecharges 15");
		
	}
	public static void main(String[] args) {
		 AliceBlue ab= new  AliceBlue();
		 ab.brokeragecharges();
		 ab.IPO();
		 ab.StockInfo();
		 ab.holidays();
	}

}

