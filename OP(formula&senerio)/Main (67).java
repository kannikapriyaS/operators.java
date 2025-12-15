//Write a Java Program to find the perimeter of a rectangle.

import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int length=sc.nextInt();
        int width=sc.nextInt();
        int perimeter=2*(length+width);
        System.out.println(perimeter);
    }
}