package Practice;
@FunctionalInterface
public interface Razopay {
	public abstract String payment();
public static void main(String[] args) {
	Razopay r1= new Razopay() {

		@Override
		public String payment() {
		
			return "payment success";
		}
		
	};
String result= r1.payment();
System.out.println(result);
System.out.println("=================");
Razopay r2=   ()->"payment success";
	
	

String result2= r2.payment();
System.out.println(result2);
	
	
}

}