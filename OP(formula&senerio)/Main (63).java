//Q12.Write a java Program to calculate cost price given selling price and loss.

import java.util.Scanner;
 public class Main{
     public static void main(String[] args){
         Scanner sc= new Scanner(System.in);
         
       int cost_price=sc.nextInt();
       
       int loss=sc.nextInt();
       
       int Selling_price=(cost_price-loss);
       
       
                  
  
         System.out.println("Selling_price: "+Selling_price);
     }
 }