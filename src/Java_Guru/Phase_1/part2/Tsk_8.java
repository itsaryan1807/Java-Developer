package Java_Guru.Phase_1.part2;

import java.util.Scanner;

public class Tsk_8 {
    public static void main(String[] args) {
        /*
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String inputString = scanner.nextLine();
        scanner.close();a

        String reversedString = "";
        for (int i = inputString.length() - 1; i >= 0; i--) {
            reversedString += inputString.charAt(i);
        }

        System.out.println("Reversed String: " + reversedString);

         */
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String inputString = scanner.nextLine();
        scanner.close();

        StringBuilder sb = new StringBuilder(inputString);
        String reversedString = sb.reverse().toString();

        System.out.println("Reversed String: " + reversedString);
    }
}
