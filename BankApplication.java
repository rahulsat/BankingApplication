package abc;


import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1️⃣ Create a Customer
        System.out.println("Enter Customer Details:");
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Designation: ");
        String designation = sc.nextLine();

        Customer customer = new Customer(id, name, age, email, designation, "");

        // 2️⃣ Create a Bank
        Bank bank = new Bank();
        System.out.println("\nWelcome to " + bank.getBankName());

        // 3️⃣ Create Account1
        System.out.print("Enter Account Type (Savings/Current): ");
        String accType = sc.nextLine();
        System.out.print("Enter initial deposit: ");
        double initialDeposit = sc.nextDouble();

        customer.setAccountType(accType); // Set account type in customer
        bank.createAccount(customer, accType, initialDeposit);

        // 4️⃣ Perform Operations
        boolean exit = false;
        while (!exit) {
            System.out.println("\nChoose Operation:");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Account Details");
            System.out.println("4. Exit");
            System.out.print("Option: ");
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    bank.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    bank.withDrawal(withdrawAmount);
                    break;
                case 3:
                    bank.showAccountDetails();
                    break;
                case 4:
                    exit = true;
                    System.out.println("Thank you for using " + bank.getBankName());
                    break;
                default:
                    System.out.println("Invalid option! Try again.");
            }
        }

        sc.close();
    }
}

