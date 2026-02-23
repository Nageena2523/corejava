package oops;

public class Grow extends NSE{

	@Override
	public void brokeragecharges() {
	System.out.println("brokeragecharges 20");
		
	}
	public static void main(String[] args) {
		Grow g= new Grow();
		g.brokeragecharges();
		g.StockInfo();
		g.IPO();
		g.holidays();
	}

}
