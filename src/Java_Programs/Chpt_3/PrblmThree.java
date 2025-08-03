package Java_Programs.Chpt_3;

public class PrblmThree {
    public static void main(String[] args) {
        String letter = "Dear <|Name|>, Thanks a lot!";
        letter = letter.replace("<|Name|>", "Aryan");
        System.out.println(letter);
    }
}
 