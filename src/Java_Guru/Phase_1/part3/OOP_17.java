package Java_Guru.Phase_1.part3;

class Person_2 {
    String name;
    int age;
    String address;

    Person_2(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    Person_2() {}
    void setName(String name) {
        this.name = name;
    }

    void setAge(int age) {
        this.age = age;
    }

    void setAddress(String address) {
        this.address = address;
    }

    void display() {
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Address : " + address);
    }
}
public class OOP_17 {
    public static void main(String[] args) {
        Person_2 pr = new Person_2();
        pr.setName("Muddassir");
        pr.setAge(30); // Example age
        pr.setAddress("A/P ashta, Tal - Walwa, Dist - Sangli");
        pr.display();

    }
}
