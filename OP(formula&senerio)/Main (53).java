//Q1.Write a java Program to print Price After Discount
import java.util.Scanner;
 public class Main{
     public static void main(String[] args){
         Scanner sc= new Scanner(System.in);
         
        double orginalPrice = sc.nextDouble();
        double discount = sc.nextDouble();
        
        double discountAmount = orginalPrice*discount/100;
        double finalPrice = orginalPrice-discountAmount;
        
        System.out.println ("disccountAmount: "+discountAmount);
        System.out.println("finalPrice: " +finalPrice);
     }
 }