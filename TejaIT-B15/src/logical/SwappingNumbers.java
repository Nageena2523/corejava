package logical;

public class SwappingNumbers {
	
	public static void main(String[] args) {
		int i= 10;
		int j= 20;
		i=i+j;    //  10+20
		j=i-j;   // 30-20
		i= i-j;  // 30-10      
		System.out.println("i::"+i);
		System.out.println("j::"+j);
				
	}

}




