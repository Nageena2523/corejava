package loops;

public class ForTest {
	
	
		
			
		
	
	public void Test() {
		
		
		// int i=10;  initialization  condition  decrement / increment
		for (int i=1; i<10; i++) {
			
			System.out.println(i);
		}
	}
public void Test2() {
		
		
		// int i=10;
		for (int i=10; i>1; i--) {
			
			System.out.println(i);  // execution
		}
	}
	
	public static void main(String[]args) {
		ForTest ft= new ForTest();
		ft.Test();
		ft.Test2();
	}

}

