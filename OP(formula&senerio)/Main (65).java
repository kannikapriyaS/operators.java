//Q13.Write a java Program to Mangoes Discount (Buy 3 Get 1 Free) Find Total Amount need to pay
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        int mangoes = sc.nextInt();
        int price = sc.nextInt();
        
        int groups = mangoes/4;
        
        int freeMangoes=groups;
        int paidMangoes= mangoes-freeMangoes;
        
        int totalAmount=paidMangoes*price;
        
System.out.println("Total Mangoes = " + mangoes);
        System.out.println("Free Mangoes = " + freeMangoes);
        System.out.println("Paid Mangoes = " + paidMangoes);
        System.out.println("Total Amount = " + totalAmount);
        
    }
}