//Write a Java Program to find surface area and volume of a cuboid.
import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int l=sc.nextInt();
        int w=sc.nextInt();
        int h=sc.nextInt();
        int surface_area=2*(l*w+l*h+w*h);
        int volume_of_cuboid=l*w*h;
        System.out.println(surface_area);
        System.out.println(volume_of_cuboid);
    }
}