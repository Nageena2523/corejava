package Practice;

public class Multiplechild implements ATMs,onlinetrans{
	int id = 10;
	public void cash() {
		System.out.println("cash");
	}
	public void gold() {
		System.out.println("gold");
	}
	public static void main(String[] args) {
		 Multiplechild mc= new  Multiplechild();
		 mc.cash();
		 mc.gold();
	}
	@Override
	public void onlinetrans() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void fundstransfer() {
		// TODO Auto-generated method stub
		
	}


}
