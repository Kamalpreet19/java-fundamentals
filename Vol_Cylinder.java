/*Write a program to calculate the volume of a cylinder. Take the radius and height as 
inputs and use the formula: Volume = n * radius^2 * height.*/

import java.util.*;
public class Vol_Cylinder {
    float PI=3.14f;
    Scanner sc=new Scanner(System.in);

    void volume(){
        System.out.print("Enter radius:");
        float radius=sc.nextFloat();

        System.out.print("Enter height:");
        float height=sc.nextFloat();

        Float vol=PI*radius*radius*height;
        System.out.println("Volume of cylinder:" + vol);

    }
    public static void main(String args[]){
        Vol_Cylinder obj=new Vol_Cylinder();
        obj.volume();
    }
    
}
