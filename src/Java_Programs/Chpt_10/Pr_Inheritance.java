package Java_Programs.Chpt_10;

class Animal {
    String name;
    int age;

    public Animal(){
        System.out.println("Animals makes a sound");
    }
}
class Dog extends Animal {
    public Dog(){
        System.out.println("The Dog sound is barking");
    }

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return "Name: " + name;
    }
    
    public void setAge(int age){
        this.age = age;
    }
    public int getAge(){
        return age;
    }
    
}
public class Pr_Inheritance {
    public static void main(String[] args) {
        Dog myDog = new Dog();
        myDog.setName("Moti");
        myDog.setAge(7);
        System.out.println("Name : " + myDog.getName());
        System.out.println("Age: " + myDog.getAge());

    }

}
