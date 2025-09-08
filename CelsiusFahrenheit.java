/*Write a program that takes the temperature in Celsius as input and converts it to Fahrenheit
 using the formula: Fahrenheit = (Celsius * 9/5) + 32.*/
import java.util.*;
public class CelsiusFahrenheit {
    Scanner sc=new Scanner(System.in);

    void convert(){
        System.out.print("Enter the temperature in Celsius:");
        double celsius=sc.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;
        System.out.println("Temperature in Fahrenheit: " + fahrenheit);
    }
    public static void main(String args[]){
     CelsiusFahrenheit obj=new CelsiusFahrenheit();
     obj.convert();

    }
}

