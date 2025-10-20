package abc;

public abstract class Account {

	private int accountNumber;
	private double balance;
	private Customer customer;
	
	public abstract void deposit(double money);
	public abstract void withdrawal(double money);
	
	protected void setBalance(double balance) {
		this.balance=balance;
	}
	
	public Account(int accountNumber,double balance,Customer customer) {
		this.accountNumber=accountNumber;
		this.balance=balance;
		this.customer=customer;
	}
	
	 public double getBalance() {
		return balance;
	 }
	 
	 public Customer getCustomer() {
		 return customer;
	 }
	 
	 public String getAccountType() {
		 return customer.getAccountType();
	 }
	 
	 public void showAccountDetails() {
		 System.out.println(customer.getEmail());
	 }
	 public void addTransaction() {
		 System.out.println("Account Number: " + accountNumber);
		    System.out.println("Customer Name: " + customer.getName());
		    System.out.println("Email: " + customer.getEmail());
		    System.out.println("Account Type: " + customer.getAccountType());
		    System.out.println("Balance: " + balance);
	 }
	 
}
