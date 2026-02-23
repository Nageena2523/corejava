package loops;

public class BookMyShow {
	public void ticketbooking(String catg) {
		if(catg.equals("platinum")) {
			System.out.println("your seat allocated in platinum category");
		}else if(catg.equals("gold")) {
			System.out.println("your seat allocated in gold category");
		}else if(catg.equals("silver")) {
			System.out.println("your seat allocated in silver category");
		}else {
			System.out.println("your seat allocated in nela ticket");
		}
	}
	public static void main(String[]args) {
		BookMyShow bm= new BookMyShow();
		bm.ticketbooking("gold");
	}

}
