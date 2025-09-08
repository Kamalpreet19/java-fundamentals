
/*Write a program to calculate the perimeter of a rectangle. Take the length and width as inputs
 and use the formula:
Perimeter = 2 * (length + width). */

import java.util.*;
public class Peri_Rectangle {
    Scanner sc=new Scanner(System.in);

    void peri(){
        System.out.print("Enter length:");
        double len=sc.nextDouble();

        System.out.print("Enter width:");
        double width=sc.nextDouble();

        double perimeter=2*(len+width);
        System.out.println("Perimeter of rectangle:" +perimeter);
    }

    public static void main(String args[]){
        Peri_Rectangle obj=new Peri_Rectangle();
        obj.peri();
    }
    
}
