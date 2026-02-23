package variabels;

public class VariabelsTest2 {
	int id =10;// instance variable
	public int xyz() {
		int id= 20;
		this.id= 30;
		System.out.println(id);
		System.out.println(this.id);
		System.out.println(id);
		System.out.println(id);
		     return 0;
	}
	public static void main(String[]args) {
		VariabelsTest2 vt2= new VariabelsTest2();
		vt2.xyz();
		
	}
	

}
