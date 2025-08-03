package Java_Guru.Phase_1.part3;
class Employee {
    private String name;
    private int salary;

    public String getName(){
        return name;
    }
    public void setName(String newName){
        this.name = newName;
    }

    public int getSalary(){
        return salary;
    }
    public void setSalary(int newSalary){
        this.salary = newSalary;
    }
}
public class OOP_7 {
    public static void main(String[] args) {
        Employee obj = new Employee();
        obj.setName("Aryan");
        obj.setSalary(100000);
        System.out.println("Name : " + obj.getName());
        System.out.println("Salary : " + obj.getSalary());
    }
}
