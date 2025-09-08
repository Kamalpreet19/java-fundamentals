/*Write a program to calculate simple interest using the formula:
Simple Interest = (Principal * Rate * Time) / 100.
Take Principal, Rate, and Time as inputs from the user. */

import java.util.*;
public class SimpleInterest {
    Scanner sc=new Scanner(System.in);

    void input(){
        System.out.print("Enter principal:");
        double p=sc.nextDouble();

        System.out.print("Enter Rate:");
        double r=sc.nextDouble();

        System.out.print("Enter Time:");
        double t=sc.nextDouble();

        double SI=(p*r*t)/100;
        System.out.println("Simple Interest is:" + SI);
    }

    public static void main(String args[]){
        SimpleInterest obj=new SimpleInterest();
        obj.input();
    }
    
}
