package InterfaceTest;

public class TestBank {

	public static void main(String[] args) {
		
		
		HDFCBank hd = new HDFCBank();
		
		hd.cash();
		hd.cradit();
		hd.dabit();
		hd.carLoan();
		hd.homeLoan();
		hd.businessLoan();
		
		
		USBank us = new HDFCBank();
		
		us.cash();
		us.cradit();
		us.dabit();
		
		
		
		
	}

}
