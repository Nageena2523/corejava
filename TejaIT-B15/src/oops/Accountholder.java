package oops;
//encapsulatioin  is  protecting the data by using private properties .
// if u want to access the data by using public getter ,setter methods 
// setter method is only for initiaizing (write the data) 
// getter method is only for reading the data
// 
public class Accountholder {
	private String holderName; 
	private int accountnumber;
	private  int balance;
	private String ifsc;
	public String getHolderName() {
		return holderName;
	}
	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}
	public int getAccountnumber() {
		return accountnumber;
	}
	public void setAccountnumber(int accountnumber) {
		this.accountnumber = accountnumber;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		
		if(balance<0)
			throw new IllegalStateException("balance cannot be negative");
		this.balance = balance;
	}
	public String getIfsc() {
		return ifsc;
	}
	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}
	public static void main(String[] args) {
		Accountholder a= new Accountholder();
		a. getHolderName();
		
	}
	

}
