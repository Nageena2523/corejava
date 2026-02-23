package Filehanling;

import java.io.Serializable;

public class Customer implements Serializable {
	int cid;
	String name;
	long CardNum;
	transient int cvv;
	static int pin;
	public Customer(int cid, String name, long cardNum, int cvv,int pin) {
		super();
		this.cid = cid;
		this.name = name;
		CardNum = cardNum;
		this.cvv = cvv;
		this.pin=pin;
	}
	@Override
	public String toString() {
		return "Customer [cid=" + cid + ", name=" + name + ", CardNum=" + CardNum + ", ]";
	}
	
	
	
	
	
	
	
	
	

}
