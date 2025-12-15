//Write a Java Program to find the distance between two points.
public class Main{
    public static void main(String[] args){
        double x1 = 2;
        double y1 = 4;
        double x2 = 3;
        double y2 = 5;
        
        double distance = Math.sqrt((x2-x1)*(x2-x1)+(y2-y1)*(y2-y1));
        
        System.out.println("Distance between two points: " + distance);
}
}