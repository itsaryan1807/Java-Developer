package Java_Programs.Chpt_13;

class Mythread extends Thread {
    public void run(){
            int i = 0;
            while (i < 5) {
                System.out.println("Good Morning");
                i++;
            }
        }
}

class Mythread2 extends Thread {
    public void run(){
        int i = 0;
        while (i < 5) {
            System.out.println("Welcome ");
            i++;
        }
    }
}
public class prblm_one {
    public static void main(String[] args) {
        Mythread mone = new Mythread();
        Mythread2 mtwo = new Mythread2();
        mone.start();
        mtwo.start();
    }
    
}
