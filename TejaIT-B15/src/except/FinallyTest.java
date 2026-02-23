package except;

public class FinallyTest {
	// either exception getting or not always finally block will execute
	public void m1() {
		try {
		int i= 100;
		int j= 0;
		int k= i/j;
		System.out.println(k);
		System.out.println("try block");
		}catch(ArithmeticException e) {
			e.printStackTrace();
			System.out.println("catch block");
		}
		finally {
			System.out.println("final block");
		}
	}
public static void main(String[] args) {
	FinallyTest ft= new FinallyTest();
	ft.m1();
}
}
