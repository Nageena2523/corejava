package Practice;

public interface Interface1 {
	public static final int  id = 10; // by default variables
	String name= "nageema";
	double amt= 10000;
	
 public void s1() {   //  wecant crteate normal methodas
	 
 }
 
 public void n1();  // we can allow abstrct methods 
 {
	       //  we cant create instance block
 }
 static {
	         // we cant allow stattic block
 }
 public Interface1() {        // we cant create constructer
	 
 }
 
 
public static void main(String[] args) {
	Interface1 i1= new Interface1();   // interface cant create object
}

}
