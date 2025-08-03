package Java_Programs.Chpt_9;

public class GettSett {
    private String name;
    private int rollno;

    public String getName(){
        return name;
    }
    public void setName(String n){
        name = n;
    }
    
    public void setId(int rno){
        rollno = rno;
    }
    public int getId(){
        return rollno;
    }
    public static void main(String[] args) {
        GettSett obj = new GettSett();
        obj.setName("Aryan");
        obj.setId(2203107);
        System.out.println("Name : " + obj.getName());
        System.out.println("PRN No : " + obj.getId());
    }
}
