//Q11.Write a java Program to calculate selling price given cost price and profit.
import java.util.Scanner;
 public class Main{
     public static void main(String[] args){
         Scanner sc= new Scanner(System.in);
         
       int cost_price=sc.nextInt();
       
       int profit=sc.nextInt();
       
       int Selling_price=(cost_price+profit);
       
       
                  
  
         System.out.println("Selling_price: "+Selling_price);
     }
 }