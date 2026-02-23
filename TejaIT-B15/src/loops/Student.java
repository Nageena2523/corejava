package loops;

public class Student {
	public void result (int marks) {
		if(marks>34 && marks<=50) {
			System.out.println(" pass in third class...");
		}else if (marks>50&& marks<=75) {
			System.out.println("pass in second class...");
		}else if(marks>75&& marks<=100) {
			System.out.println("pass in first class..");
		}
		else {
			System.out.println("student fail...");
		}
	}
	public static void main(String[]args) {
		Student s1= new Student();
		s1.result(25);
	}

}
