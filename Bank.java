	package abc;
	
	public class Bank {
	    public static String BankName="RJA bank";
	    private Account account;
	    private Customer customer;
	    
	    public void createAccount(Customer customer,String accountType,double money) {
	    	this.customer=customer;
	    	if(accountType.equalsIgnoreCase("savings")) {
	    		account=new SavingsAccount(customer.getId(),money,customer);
	    		System.out.println("Savings Account created successfully at " + BankName);
	    	}
	    	else if(accountType.equalsIgnoreCase("savings")) {
	    		account=new CurrentAccount(customer.getId(),money,customer);
	    		System.out.println("Savings Account created successfully at " + BankName);
	    	}
	    	else {
	    		System.out.println("Invalid..................");
	    	}
	    }
	    
	    public void deposit(double amount) {
	    	if(account!=null) {
	    		account.deposit(amount);
	    	}
	    	else {
	    		System.out.println("No account found. Please create an account first.");
	    	}
	    }
	    public void withDrawal(double amount) {
	    	if(account!=null) {
	    		account.withdrawal(amount);
	    	}
	    	else {
	    		System.out.println("No account found. Please create an account first.");
	    	}
	    }
	    public void showAccountDetails() {
	        if (account != null) {
	            System.out.println("\n=== Account Details ===");
	            account.addTransaction();
	        } else {
	            System.out.println("No account exists for this customer.");
	        }
	    }
	    public Account getAccount() {
	        return account;
	    }
	    public String getBankName() {
	    	return Bank.BankName;
	    }
	}
