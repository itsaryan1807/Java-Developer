package Java_Guru.Phase_1.part3;

public class OOP_23 {
    public static void main(String[] args) {
        System.out.println("This code demonstrates the key principles of Object-Oriented Programming (OOP) in designing a banking system:");
        System.out.println("1. Abstraction:\n" +
                "The BankAccount class defines an abstract concept of a bank account, providing essential methods like deposit(), withdraw(), showBalance(), and checkBalance().\n" +
                "The withdraw() method is abstract, enforcing that each account type implements its own withdrawal logic.\n");
        System.out.println("2. Encapsulation:\n" +
                "Private variables (accountNumber and balance) ensure data protection.\n" +
                "getBalance() and setBalance() provide controlled access to these variables.\n");
        System.out.println("3. Inheritance:\n" +
                "SavingsAccount and CurrentAccount extend BankAccount, inheriting common methods while implementing specific behavior for withdrawals and interest.\n");
        System.out.println("4. Polymorphism:\n" +
                "The overridden withdraw() method in both subclasses allows different withdrawal logic for each account type.\n" +
                "This enables flexibility and cleaner code management.\n");
        System.out.println("Overall, OOP allows clear separation of responsibilities, better code reuse, and easier maintenance in this banking system.");
    }
}
