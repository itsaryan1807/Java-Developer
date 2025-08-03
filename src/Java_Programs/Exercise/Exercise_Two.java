package Java_Programs.Exercise;

import java.util.Scanner;

public class Exercise_Two {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*
         0 - rock
         1 - paper 
         2 -scissor
         */
        System.out.println("Enter the user Input : ");
        int userInput = sc.nextInt();

        if (userInput == 0){
            System.out.println("The User Input is : " + userInput + " Rock");
        }
        else if (userInput == 1) {
            System.out.println("The User Input is : " + userInput + " Paper");
        } else {
            System.out.println("The User Input is : " + userInput + " Scissors");
        }

        int compInput = (int)(Math.random() * 3);

        if (compInput == 0){
            System.out.println("The Computer Input is : " + compInput + " Rock");
        }
        else if (compInput == 1) {
            System.out.println("The Computer Input is : " + compInput + " Paper");
        } else {
            System.out.println("The Computer Input is : " + compInput + " Scissor");
        }

        if (userInput == compInput) {
            System.out.println("Match Draw");
        }
        else if ((userInput == 0 && compInput == 2) || 
                 (userInput == 1 && compInput == 0) || 
                 (userInput == 2 && compInput == 1)) {
            System.out.println("User Won");
        }
        else {
            System.out.println("Computer Won");
        }
    sc.close();
    }
}
