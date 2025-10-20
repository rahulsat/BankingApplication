package abc;

public class CurrentAccount extends Account {
		 private double tax=1.5;
	      public CurrentAccount(int accountNumber,double balance,Customer customer) {
	    	    super(accountNumber,balance,customer);
	      }
		  public void deposit(double money) {
			setBalance(getBalance()+money-tax);
			System.out.println("deposited money is :"+getBalance());
			
		  }
		  public void withdrawal(double money) {
			if(getBalance()<money) {
				System.out.println("Insuffient funds");
			}
			else {
				setBalance(getBalance()-money-tax);
			}
		  }
}
