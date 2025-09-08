/*Write a program that takes the distance in kilometers as input from the user and 
converts it into miles using the formula:Miles = Kilometers * 0.621371.*/

import java.util.*;
public class Kilometer_to_meter {
    Scanner sc=new Scanner(System.in);

    void distance(){
        System.out.print("Enter distance in kilometers: ");
        double kilometers = sc.nextDouble();

        double miles = kilometers * 0.621371;

        System.out.println(kilometers + " kilometers = " + miles + " miles");

    }
    public static void main(String args[]){
        Kilometer_to_meter obj=new Kilometer_to_meter();
        obj.distance();
    }
}
