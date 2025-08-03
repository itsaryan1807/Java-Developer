package Java_Programs.Chpt_13;

class Thread12 extends Thread{
    public void run(){
        System.out.println("Welcome");
    }
}
class Thread21 extends Thread {
    public void run() {
            System.out.println("Good morning");
        }
    }
    public class prbm_three  {
    public static void main(String[] args) {
        Thread12 t1= new Thread12();
        Thread21 t2= new Thread21();
        t1.start();
        t2.start();
        t1.setPriority(5);
        t2.setPriority(1);

        System.out.println(t1.getPriority());
        System.out.println(t2.getPriority());
    }
}

