package Java_Programs.Chpt_15;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
public class Probm_3 {
    public static void main(String[] args) {
        // Get the current time
        LocalTime currentTime = LocalTime.now();
        
        // Define the desired time format
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        
        // Format the current time and print it
        String formattedTime = currentTime.format(timeFormatter);
        System.out.println("Current Time: " + formattedTime);
    }
}
