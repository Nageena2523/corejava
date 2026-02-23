package except;

public class InsufficientFundsException extends RuntimeException{
// create custom exception
	// create extends to parent exception class
	//create zero arg constructer for  no detailed message
	// create arg constructer for specified detailed message
	
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public InsufficientFundsException() {
		super();    //contructer
	}
	public InsufficientFundsException(String s) {
		super(s);
	}
	
	
	
	

}
