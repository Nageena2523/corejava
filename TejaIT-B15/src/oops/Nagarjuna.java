package oops;

public class Nagarjuna extends NagashwarRao   {
	public void  land() {
    System.out.println("parent land...");
	}
	public void house() {
		System.out.println("parenr house");
	}
	
	public static void main(String[]args) {
		Nagarjuna n= new Nagarjuna();
		n.land();
		n.house();
		n.studio();
		n.cycle();
		
	}

}
