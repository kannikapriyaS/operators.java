//Q24. Write a Java Program to print current time in the format HH:MM:SS.
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Date date = new Date();
        System.out.println(date.getHours() + ":" + date.getMinutes() + ":" + date.getSeconds());
    }
}
