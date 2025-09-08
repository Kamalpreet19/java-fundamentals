/*Write a program that takes three numbers as input from the user and prints their average. */
import java.util.*;
public class AvgNum {
    Scanner sc=new Scanner(System.in);
    void avg(){
        System.out.print("Enter first number:");
        double num1=sc.nextDouble();

        System.out.print("Enter second number:");
        double num2=sc.nextDouble();

        System.out.print("Enter third number:");
        double num3=sc.nextDouble();

        double average=(num1+num2+num3)/3;
        System.out.println("Average of three numbers:" +average);
    }

    public static void main(String args[]){
        AvgNum obj=new AvgNum();
        obj.avg();
    }
}
