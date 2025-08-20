package InterfaceTest;

public class HDFCBank implements USBank, CanedaBank{
	
	
	public void cradit(){
		
		System.out.println("USBank --- Cradit method");
	}
	
	public void cash(){
		
		System.out.println("USBank --- Cash method");
	}
	
	public void dabit(){
		
		System.out.println("USBank --- dabit method");
	}
	
	
	public void carLoan(){
		
		System.out.println("HDFCBank ---- CarLoan Method");
	}
	
	public void homeLoan(){
		
		System.out.println("HDFCBank --- HomeLoan Method");
	}
	
	public void businessLoan(){
		
		System.out.println("CanedaBank ----- Business Loan Method");
	}

	

}
