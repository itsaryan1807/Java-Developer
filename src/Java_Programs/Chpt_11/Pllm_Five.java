package Java_Programs.Chpt_11;

interface TVremote {
    public void changeChannel();
}
interface SmartTVRemote extends TVremote {
    public void playMusic();
}
class Television implements SmartTVRemote {
    public void changeChannel(){
        System.out.println("TV remote can change channels");
    }
    public void playMusic(){
        System.out.println("Smart TV remote can play music also");
    }
}
public class Pllm_Five {
    public static void main(String[] args) {
        Television tv = new Television();
        tv.changeChannel();
        tv.playMusic();
    }
}
