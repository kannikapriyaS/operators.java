//Q8.Write a java Program to Calculate Total Cakes Made
import java.util.Scanner;
 public class Main{
     public static void main(String[] args){
         Scanner sc= new Scanner(System.in);
         
       int Number_of_batches=sc.nextInt();
       
       int cake_per_batches=sc.nextInt();
       
       int Total_cakes_made= Number_of_batches*cake_per_batches;
       
       
                  
  
         System.out.println("Total_cakes_made: "+Total_cakes_made);
     }
 }