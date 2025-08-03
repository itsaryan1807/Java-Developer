package Java_Programs.Chpt_9;

public class Employee {
    String name;
    int salary;
    public Employee(String nm, int slr){
        name = nm;
        salary = slr;
    }
    public static void main (String[] args) {
        Employee obj = new Employee("aryan", 70000);
        System.out.println("Name : " + obj.name);
        System.out.println("Salary : " + obj.salary);

    }
    
}
