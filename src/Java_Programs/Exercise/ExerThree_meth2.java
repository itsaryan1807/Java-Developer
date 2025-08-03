package Java_Programs.Exercise;

import java.util.Scanner;

public class ExerThree_meth2 {
    Scanner obj = new Scanner(System.in);
    int a;
    int b;
    int noofguesses;

    public void setNoofguesses(int noofguesses) {
        this.noofguesses = noofguesses;
    }

    public int getNoofguesses() {
        return noofguesses;
    }

    public ExerThree_meth2() {
        a = (int) (Math.random() * 101);
    }

    public int userInput() {
        System.out.print("Enter a number: ");
        b = obj.nextInt();
        noofguesses++; // Increment number of guesses
        return b;
    }

    public void isCorrectNumber() {
        if (a == b) {
            System.out.println("The User number and random number match!");
        } else if (b > a) {
            System.out.println("The User Number is bigger than the random number! Please try again...");
        } else {
            System.out.println("The User Number is smaller than the random number! Please try again...");
        }
    }

    public static void main(String[] args) {
        ExerThree_meth2 aryan = new ExerThree_meth2();
        
        // Loop until the correct number is guessed
        while (true) {
            aryan.userInput();
            aryan.isCorrectNumber();
            if (aryan.a == aryan.b) {
                System.out.println("Number of guesses: " + aryan.getNoofguesses());
                break;
            }
        }
    }
}
