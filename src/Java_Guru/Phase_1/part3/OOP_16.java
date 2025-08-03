package Java_Guru.Phase_1.part3;

class Calculator {
    int add(int a, int b){
        return a + b;
    }

    int add(int a, int b, int c){
        return a + b + c;
    }

    int add(int a, int b, int c, int d){
        return a + b + c + d;
    }
}
public class OOP_16 {
    public static void main(String[] args) {
        Calculator calci = new Calculator();
        System.out.println(calci.add(3, 4));
        System.out.println(calci.add(1, 2, 3));
        System.out.println(calci.add(3, 5,7,9));

    }
}
