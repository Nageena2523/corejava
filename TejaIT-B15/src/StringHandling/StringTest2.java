package StringHandling;

public class StringTest2 {
	public static void main(String[] args) {
		
		// scp does't allow duplicate objects
		//before creating a new object in scp the object will campare with .equals method
		//if same object is available in scp,the new object wont create
		//but in heap always create new object it does not consider duplication bcz it aways create new object
		// literal - scp
		//object in -heap
		String s1= new String("java");
		String s2= "Teja";
		String s3= new String ("java");
		String s4= "Teja";
		String s5= "java";
		String s6= new String ("Teja");
		String s7= "bharath";
		String s8= "Teja";
		String s9= new String("Teja");
		//== campares the object refereences
		
		
		System.out.println(s1==s2);
		System.out.println(s1==s3);
		System.out.println(s2==s4);
		System.out.println(s4==s5);
		System.out.println(s5==s2);
		System.out.println(s7==s8);
		
		
		System.out.println("----------------------------------------------");
		//.equals compare the content it deos not care about address and memory location
		System.out.println(s1.equals(s2));
		System.out.println(s2.equals(s9));
		System.out.println(s3.equals(s8));
		System.out.println(s4.equals(s7));
		System.out.println(s5.endsWith(s1));
		
		
		
		
	}
	
	
	
	
	

	

}
