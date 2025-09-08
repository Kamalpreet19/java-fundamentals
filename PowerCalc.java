/*Write a program that takes two numbers as input: a base and an exponent, and prints the
 result of base raised to the exponent (without using loops or conditionals). */

import java.util.*;
public class PowerCalc {
    Scanner sc=new Scanner(System.in);

    void input(){
        System.out.print("Enter base:");
        double base=sc.nextDouble();

        System.out.print("Enter exponent:");
        double exponent=sc.nextDouble();

        double result=Math.pow(base, exponent);
        System.out.println("Result is:" + result);

    }

    public static void main(String args[]){
        PowerCalc obj=new PowerCalc();
        obj.input();
    }
}
