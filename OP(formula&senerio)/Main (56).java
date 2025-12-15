//Q4.Write a java Program to Calculate the Distance Travelled
import java.util.Scanner;
 public class Main{
     public static void main(String[] args){
         Scanner sc= new Scanner(System.in);
         
         double speed=sc.nextDouble();
                  double time=sc.nextDouble();

         double Distance_travelled=speed*time;
         
         System.out.println(Distance_travelled);
     }
 }