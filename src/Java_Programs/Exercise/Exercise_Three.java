package Java_Programs.Exercise;

import java.util.Scanner;
public class Exercise_Three {
    Scanner obj = new Scanner(System.in);
    int a;
    int b;
    int noofguesses = 0;
    
    public int getNoofguesses(){
        return noofguesses;
    }

    public void setNofguesses(int noofguesses) {
        this.noofguesses = noofguesses;
    }

    public Exercise_Three (){
        a = (int) (Math.random() * 101);
    }
    public int userInput(){
        System.out.print("Enter a number: ");
        b = obj.nextInt();
        return b;
    }
    boolean isCorrectNumber(){
        noofguesses++;
        if(a == b){
            System.out.println("The User number and random is correct");
            return true;
        }
        else if (b > a) {
            System.out.println("The User Number is bigger than random number!!! Please try again...");
            return false;
        }
        else {
            System.out.println("The User Number is Smaller than random number!!! Please try again...");
            return false;
        }
    }
    public static void main(String[] args) {
        Exercise_Three aryan = new Exercise_Three();
        boolean c = false;
        while (!c) {
            aryan.userInput();
            c = aryan.isCorrectNumber();
        }
        
    }
    
}
