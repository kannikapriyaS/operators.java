//Q2.Write a java Program to Convert Minutes to Seconds
import java.util.Scanner;
 public class Main{
     public static void main(String[] args){
         Scanner sc= new Scanner(System.in);
         
         double Minutes = sc.nextDouble();
         
         double Seconds = Minutes*60;
         
         System.out.println(Seconds);
     }
 }