package Practice;

public class oops 
{
	int parentid =12334;
	String parentname= "nageeena";
	public void house() {
		System.out.println("parent house ");
	}
	public void land() {
		System.out.println("parent land ");
	}
	
	public static void main(String[] args) {
		oops op= new oops();
	System.out.println(op.parentid);
	System.out.println(op.parentname);
	op.house();
	op.land();
		
	}
	

}
