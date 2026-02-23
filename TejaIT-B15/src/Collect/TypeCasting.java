package Collect;

public class TypeCasting {
	public static void main(String[] args) { 
		int i= 10;           // implicit type casting  === small datatypes values convert to large data type
	   long l= i;
	   
	   long l2= 500;
	   int i2=(int) l2;            // explicit type casting=== converting a large data type to smaller one
	   
	   Object obj= "nageena";
	   String s= (String)obj;
	   
	   byte b1= 123;
	   short s1= b1;           // implicit type casting 
	   
	   short s2= 1234;
	   byte b2= (byte)s2;    // explicit type casting

	    
	   float f1= 12.6f;
	   double d1= f1;
	   
	   Object obj1 = 'a';
	   char c= (char)obj1;
	   
		Object obj2= true;
		boolean b3= (boolean)obj2;
		
	}

}
