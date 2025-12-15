//Write a Java Program to find surface area and volume of a cylinder.
import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        double r=sc.nextDouble();
        double h=sc.nextDouble();
        
        double surface_area=2*Math.PI*h+r;
        double volume_of_cylinder=Math.PI*r*r*h;
        System.out.println(surface_area);
        System.out.println(volume_of_cylinder);
    }
}