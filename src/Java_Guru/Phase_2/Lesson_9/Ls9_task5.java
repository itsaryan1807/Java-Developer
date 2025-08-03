package Java_Guru.Phase_2.Lesson_9;

class UserAccount {
    String username;
    String email;

    //static and static block
    static String platformName;
    static {
        platformName = "CodeVerse";
        System.out.println("Welcome to " + platformName + "!");
    }

    //IIB
    {
        System.out.println("Initializing UserAccount...");
    }

    //Constructor
    public UserAccount(String username, String email) {
        this.username = username;
        this.email = email;
    }

}
public class Ls9_task5 {
    public static void main(String[] args) {
        UserAccount user1 = new UserAccount("Gudee", "gudee@gmail.com");
        UserAccount user2 = new UserAccount("Bob", "bob@example.com");

        System.out.println("User 1: " + user1.username + ", " + user1.email);
        System.out.println("User 2: " + user2.username + ", " + user2.email);
    }
}
