package abc;

public class SavingsAccount extends Account{
      public SavingsAccount(int accountNumber,double balance,Customer customer) {
    	    super(accountNumber,balance,customer);
      }
	  public void deposit(double money) {
		setBalance(getBalance()+money);
		System.out.println("deposited money is :"+getBalance());
		
	  }
	  public void withdrawal(double money) {
		if(getBalance()<money) {
			System.out.println("Insuffient funds");
		}
		else {
			setBalance(getBalance()-money);
		}
	  }
}
