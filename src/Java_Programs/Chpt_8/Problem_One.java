package Java_Programs.Chpt_8;

class Employee {
    String name;
    int salary;

    public int getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String n) {
        name = n;
    }
}

public class Problem_One {
    public static void main(String[] args) {
        Employee object = new Employee();
        object.setName("Muddassir");
        object.salary = 70000;
        System.out.println("Name: " + object.getName());
        System.out.println("Salary: " + object.getSalary());
    }   
}
