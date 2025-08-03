package Java_Guru.Phase_2.Lesson_9;
class Order{
    int orderId;
    String CustomerName;
    static {
        System.out.println("E-commerce System Initialized...");
    }
    {
        System.out.println("New Order is being processed");
    }
    public Order(int orderId, String CustomerName){
        this.orderId = orderId;
        this.CustomerName = CustomerName;
        System.out.println("Order created with ID: " + orderId + ", Customer: " + CustomerName);
    }
}
public class Ls9_task6 {
    public static void main(String[] args) {
    Order order1 = new Order(123, "Muddassir");
    Order order2 = new Order(456, "Aryan");

    }
}
