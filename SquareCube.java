//Write a program to calculate the square and cube of a number using * operator
import java.util.*;
public class SquareCube {
    Scanner sc=new Scanner(System.in);

    void square_cube(){
        System.out.print("Enter number:");
        float num=sc.nextFloat();
        float square=num*num;
        System.out.println("Square of number=" + square);

        float cube=num*num*num;
        System.out.println("Cube of number=" + cube );
    }
    public static void main(String args[]){
        SquareCube obj=new SquareCube();
        obj.square_cube();
    }
}
