package variabels;

public class Methods11 {
	public byte id() {
	return 123;
	}
	public short num() {
		return 234;
	}
	public int value() {
		return 1234;
	}
	public long mobile() {
		return 2334L;
	}
	public char grade() {
		return 'a';
	}
	public float miles() {
		return 2.5f;
	}
	public double amt() {
		return 1000.0;
	}
	public boolean areyoudeveloper() {
		return true;
	}
	
	public static void main(String[]args) {
		Methods11 m11= new Methods11();
		byte val= m11.id();
		System.out.println(val);
		short val1= m11.num();
		System.out.println(val1);
		int val2= m11.value();
		System.out.println(val2);
		long val3 =m11.mobile();
		System.out.println(val3);
		float val4 = m11.miles();
		System.out.println(val4);
		double val5 = m11.amt();
		System.out.println(val5);
		boolean val6=m11.areyoudeveloper();
		System.out.println(val6);
		char val7= m11.grade();
		System.out.println(val7);
	}

}
