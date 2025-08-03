package Java_Programs.Chpt_16;

class MyDeprecated{
    @Deprecated
    void meth1(){
        System.out.println("I am method 1");
    }
}
public class Prob_2 {
    @SuppressWarnings("deprecation")
    MyDeprecated d = new MyDeprecated();
       // d.meth1();
}
