package Java_Guru.Phase_1.part3;

class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void eat() {
        System.out.println(name + " is eating.");
    }
}

class Mammal extends Animal {
    int age;

    Mammal(String name, int age) {
        super(name); // Call Animal constructor
        this.age = age;
    }

    void walk() {
        System.out.println(name + " is walking.");
    }
}

class Dog extends Mammal {
    String breed;

    Dog(String name, int age, String breed) {
        super(name, age); // Call Mammal constructor
        this.breed = breed;
    }

    void bark() {
        System.out.println(name + " the " + breed + " is barking.");
    }
}

public class OOP_11 {
    public static void main(String[] args) {
        Dog dog = new Dog("Max", 3, "Golden Retriever");
        dog.eat(); // From Animal class
        dog.walk(); // From Mammal class
        dog.bark(); // From Dog class
    }
}
