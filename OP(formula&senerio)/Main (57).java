//Q7.Write a java Program to Distribute Candies Equally Among People:
import java.util.Scanner;
 public class Main{
     public static void main(String[] args){
         Scanner sc= new Scanner(System.in);
         
       int Candies=sc.nextInt();
       
       int People=sc.nextInt();
       
       int eachGets=Candies/People;
       
       int remaining=Candies%People;
                  
         System.out.println("eachGets: "+eachGets+"Candies");
         System.out.println("Remaining Candies: "+remaining);
     }
 }