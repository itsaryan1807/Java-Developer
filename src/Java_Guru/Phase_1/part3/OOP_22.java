package Java_Guru.Phase_1.part3;

abstract class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public abstract void withdraw(double amount); // Abstract Method

    public void showBalance() {
        System.out.println("Account Number: " + accountNumber + ", Balance: " + balance);
    }

    public void checkBalance() {
        System.out.println("Your current balance is: " + balance);
    }

    protected double getBalance() { // Encapsulated access
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }
}
class SavingsAccount extends BankAccount {
    private double interestRate = 0.05; // 5% Interest

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance()) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void applyInterest(double customInterestRate) {
        double interest = getBalance() * customInterestRate;
        deposit(interest);
        System.out.println("Interest Applied at " + (customInterestRate * 100) + "%: " + interest);
    }
}

class CurrentAccount extends BankAccount {
    private double overdraftLimit = 1000; // Allow overdraft up to $1000

    public CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance() + overdraftLimit) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Withdrawal exceeds overdraft limit!");
        }
    }
}

public class OOP_22 {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount("SAV123", 5000);
        CurrentAccount current = new CurrentAccount("CUR456", 2000);

        savings.showBalance();
        savings.deposit(1000);
        savings.withdraw(3000);
        savings.applyInterest(0.06);
        savings.showBalance();
        savings.checkBalance();

        System.out.println("----------------------");

        current.showBalance();
        current.withdraw(2500);
        current.withdraw(5000); // Exceeds overdraft
        current.deposit(3500);
        current.showBalance();
        current.checkBalance();
    }
}
