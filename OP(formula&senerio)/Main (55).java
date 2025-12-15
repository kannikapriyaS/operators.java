//Q3.Write a java Program to Split the Bill Among 3 Friends
import java.util.Scanner;
 public class Main{
     public static void main(String[] args){
         Scanner sc= new Scanner(System.in);
         
         double total_bill=sc.nextDouble();
         double each_person_amount=total_bill/3;
         
         System.out.println(each_person_amount);
     }
 }