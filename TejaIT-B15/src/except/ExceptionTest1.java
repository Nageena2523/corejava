package except;

public class ExceptionTest1 {
	
	public void airthametic() {
		//something value/zero
		System.out.println("airthametic start");
		try {
		int i=100;
		int j=0;
		int k= i/j;
		System.out.println(k);
		}catch (ArithmeticException e) {
			e.printStackTrace();     // it prints the exception            
		}
		System.out.println("airthametic end..");
	}
	public void arrayindex() {
		System.out.println("arrayindex starts...");
		try {
		int arr[]= new int[4];
	        arr[0]= 10;
	        arr[1]= 20;
	        arr[2]= 30;
	        arr[3]= 40;
	        //arr[4]= 50;
	        
	        System.out.println(arr[0]);
	        System.out.println(arr[1]);
	        System.out.println(arr[2]);
	        System.out.println(arr[3]);
	        System.out.println(arr[4]);
		}catch (ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
		}
		
		
		System.out.println("arrayindex ends....");
	}
	public void NullPointer() {
		System.out.println(" Nullpointer starts...");
		try {
		Integer i= null;
		int j= 30;
		int k= i+j;
		System.out.println(k);
		}catch (NullPointerException e) {
			e.printStackTrace();
		}
		
		System.out.println(" Nullpointer  ends....");
	}
	public void NumberFormat() {
		System.out.println("namberformat statrts");
		try {
		String s= "1234adc";
		Integer val= Integer.valueOf(s);
		System.out.println(val);
		}catch(NumberFormatException e) {
			e.printStackTrace();
		}
		
		System.out.println("numberformat ends");
	}
	
	public void interrupted() {
		System.out.println("interrupted starts..");
		for(int i=0;i<5;i++) {
			System.out.println(i);
			
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
		}
		
		
		System.out.println("interrupted ends..");
	}
	public void interrupted2() throws InterruptedException {
		for(int i= 0;i<5;i++) {
			System.out.println(i);
			Thread.sleep(5000);
		}
	}
	
	
	
	public static void main(String[] args) throws InterruptedException {
		ExceptionTest1 et= new ExceptionTest1();
		//et.airthametic();
		//et.arrayindex();
		//et.NullPointer();
		//et.NumberFormat();
		//et.interrupted();
		et.interrupted2();
		
	}

}
