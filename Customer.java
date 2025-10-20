package abc;

public class Customer {
	private int Id;
	private String name;
	private int age;
	private String email;
	private String designation;
	private String accountType;
	
	public Customer(int Id,String name,int age,String email,String designation,String accountType){
		this.Id=Id;
		this.name=name;
		this.age=age;
		this.email=email;
		this.designation=designation;
		this.accountType=accountType;
	}
	
	public void setId(int Id) {
		this.Id=Id;
	}
	public void setAge(int age) {
		this.age=age;
	}
	public void setName(String name) {
		this.name=name;
	}
	public void setEmail(String email) {
		this.email=email;
	}
	public void setDesignation(String designation) {
		this.designation=designation;
	}
	public void setAccountType(String accountType) {
		this.accountType=accountType;
	}
	public int getId() {
		return this.Id;
	}
	public int getage() {
		return this.age;
	}
	public String getEmail() {
		return this.email;
	}
	public String getDesignation() {
		return this.designation;
	}

	public String getAccountType() {
		return this.accountType;
	}
	public String getName() {
		return this.name;
	}
	public String toString() {
		return "Customer [Id=" + Id + ", name=" + name + ", age=" + age + ", email=" + email + ", designation="
				+ designation + ", accountType=" + accountType + "]";
	}
	
}
