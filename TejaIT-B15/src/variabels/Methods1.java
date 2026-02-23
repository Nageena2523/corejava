package variabels;

public class Methods1 {
	public byte id () {
		return 123;
	}
	public short num() {
		return 1234;
	}
	public int value () {
		return 2345;
	}
	public long  mobile() {
		return 1245L;
	}
	public float miles() {
		return 2.67f;
	}
	public double amt() {
		return 10000;
	}
	public char grade() {
		return 'a';
	}
	public boolean areyouindian() {
		return true;
	}
	
	
	public static void main(String[]args) {
		Methods1 m1= new Methods1();
		byte val= m1.id();
		System.out.println(val);
		short val1= m1.num();
		System.out.println(val1);
		int val2= m1.value();
		System.out.println(val2);
		long val3 = m1.mobile();
		System.out.println(val3);
		float val4= m1.miles();
		System.out.println(val4);
		double val5= m1.amt();
		System.out.println(val5);
		char val6 = m1.grade();
		System.out.println(val6);
		boolean val7= m1.areyouindian();
		System.out.println(val7);
		
		
		
	
		
		
	}

}
