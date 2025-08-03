package Java_Programs.Chpt_15;

import java.text.SimpleDateFormat;
import java.util.Date;
public class Probm_2 {
    public static void main(String[] args) {
        // Create a Date object for the current time
        Date currentDate = new Date();
        
        // Define the desired time format
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
        
        // Format the current time and print it
        String formattedTime = timeFormat.format(currentDate);
        System.out.println("Current Time: " + formattedTime);
    }
}
