package Java_Guru.Phase_1.part3;

class BanksDetails{
    static int balance;

    public static void checkBalance(){
        System.out.println(balance);
    }
    public static void deposit(int amount){
        balance = balance + amount;
        System.out.println("Balance after depositing : " + balance);
    }
    public static void withdraw(int amount){
        if (balance >= amount) {
            balance = balance - amount;
            System.out.println("Balance after withdrawing: " + balance);
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}

public class OOP_8 {
    public static void main(String[] args) {
        BanksDetails.deposit(1000);
        BanksDetails.checkBalance();
        BanksDetails.withdraw(500);
        BanksDetails.checkBalance();
        BanksDetails.withdraw(600);
        BanksDetails.checkBalance();
        BanksDetails.withdraw(100);
        BanksDetails.checkBalance();

    }
}
