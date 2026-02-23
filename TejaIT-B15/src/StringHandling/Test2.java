
package StringHandling;

public class Test2 {
	
	public void m1(String str) {
		System.out.println("String...."+str);
	}
	public void m1(StringBuffer sbf) {
		System.out.println("StringBuilder...."+sbf);
		
	}
	public void m1(StringBuilder sbu) {
		System.out.println("Stringbuffer........."+sbu);
		
	}
	public static void main(String[] args) {
		Test2 t2= new Test2();
		t2.m1("java");
		StringBuffer sbf= new StringBuffer("String Buffer value");
		t2.m1(sbf);
		StringBuilder sbu= new StringBuilder("string buider value");
		t2.m1(sbu);
		
		
	}

}
