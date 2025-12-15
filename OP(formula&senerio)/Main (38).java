//Write a Java Program to print the size of char, int, float, and double.   
import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        System.out.println("Size of char    : " + Character.BYTES + " bytes");
        System.out.println("Size of int     : " + Integer.BYTES + " bytes");
        System.out.println("Size of float   : " + Float.BYTES + " bytes");
        System.out.println("Size of double  : " + Double.BYTES + " bytes");
    }
}