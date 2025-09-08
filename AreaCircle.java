/*Write a program to calculate the area of a circle. Take the radius as input and use the 
formula:Area = п * radius^2.*/
import java.util.*;
public class AreaCircle {
    float PI=3.14f;
    Scanner sc=new Scanner(System.in);
    

    void area(){
        
        System.out.print("Enter radius:");
        float r=sc.nextFloat();

        float ar=PI*r*r;
        System.out.println("Area of circle:" +ar );
    }

    public static void main(String args[]){
        AreaCircle obj=new AreaCircle();
        obj.area();

    }
}
