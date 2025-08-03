package Java_Programs.Java_Projects;

public class Project2 {
        
        private String accountHolderName;
        private double balance;
    
        public Project2(String accountHolderName) {
            this.accountHolderName = accountHolderName;
            this.balance = 0.0; // Initial balance set to 0
        }
    
        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposited: " + amount);
            } else {
                System.out.println("Invalid deposit amount.");
            }
        }
   
        public void withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawn: " + amount);
            } else {
                System.out.println("Insufficient balance or invalid amount.");
            }
        }
    
        public double getBalance() {
            return balance;
        }
    
        public void displayAccountDetails() {
            System.out.println("Account Holder: " + accountHolderName);
            System.out.println("Current Balance: " + balance);
        }
    
        public static void main(String[] args) {
            // Create an account
            Project2 account1 = new Project2("Vasundhara Mali");
            account1.displayAccountDetails();
            account1.deposit(100000);
            account1.withdraw(5000);
            account1.displayAccountDetails();

            Project2 account2 = new Project2("Shreya Jadhav");
            account2.displayAccountDetails();
            account2.deposit(500000);
            account2.withdraw(10000);
            account2.displayAccountDetails();
    }
    
}
