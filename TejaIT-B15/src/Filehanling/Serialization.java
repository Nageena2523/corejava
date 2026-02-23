package Filehanling;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serialization {
	public static void main(String[] args) throws IOException {
		Customer c1= new Customer(123, "nageena", 1234l, 123, 0202);
		System.out.println(c1);
		FileOutputStream fos= new FileOutputStream("C:\\Users\\shaik\\OneDrive\\nageena\\customer.txt");
		ObjectOutputStream oos= new ObjectOutputStream(fos);
		                   oos.writeObject(c1);
		                   oos.close();
		                   fos.close();
		                   System.out.println("serializatin done........");
	}

}
