//Write a Java Program to find surface area, volume, and perimeter of a cube.
import java.util.Scanner;
public class Main{
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       
       double a = sc.nextDouble();
       
       double SurfaceArea=2*a*a;
       double Volume=(a*a*a);
       double perimeter_of_a_cube=12*a;
       
       System.out.println(SurfaceArea);
       System.out.println(Volume);
       System.out.println(perimeter_of_a_cube);
       
    }
}