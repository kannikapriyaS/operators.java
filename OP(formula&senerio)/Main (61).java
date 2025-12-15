//Q10.Write a java Program to calculate Salary of Employee
import java.util.Scanner;
 public class Main{
     public static void main(String[] args){
         Scanner sc= new Scanner(System.in);
         
       int Basic_salary=sc.nextInt();
       
       int Allowances=sc.nextInt();
       
              int Deductions=sc.nextInt();

       
       int Salary=(Basic_salary+Allowances-Deductions);
       
       
                  
  
         System.out.println("Salary: "+Salary);
     }
 }