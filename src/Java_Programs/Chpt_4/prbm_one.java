package Java_Programs.Chpt_4;

import java.util.Scanner;
public class prbm_one {
        public static void main(String[] args) {
            Scanner obj = new Scanner(System.in);
            System.out.println("Enter your alphabet ");
            char aplha = obj.next().charAt(0);
            
            switch (aplha) {
                case 'a':
                    System.out.println("Entered alphabet is vowel");
                    break;
                case 'e':
                    System.out.println("Entered alphabet is vowel");
                    break;
                case 'i':
                    System.out.println("Entered alphabet is vowel");
                    break;
                case 'o':
                    System.out.println("Entered alphabet is vowel");
                    break;
                case 'u':
                    System.out.println("Entered alphabet is vowel");
                    break;
            
                default:
                    System.out.println("Entered alphabet is Consonent");
                    break;
            }
            obj.close();
        }
}