//Q6.Write a java Program to Convert Bytes to bits
import java.util.Scanner;
 public class Main{
     public static void main(String[] args){
         Scanner sc= new Scanner(System.in);
         
        int Bytes = sc.nextInt();
         
        int bits = Bytes*8;
         
         System.out.println(bits);
     }
 }