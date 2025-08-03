package Java_Programs.Chpt_8;

public class CellPhone {
    void Ring() {
        System.out.println("Ringing...");
    }

    void Vibrate() {
        System.out.println("vibrating...");
    }

    void Call() {
        System.out.println("Calling...");
    }

    public static void main(String[] args) {
        CellPhone features = new CellPhone();
        features.Ring();
        features.Vibrate();
        features.Call();
    }
}
