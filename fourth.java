//Write a program to swap two numbers without using a third variable 
public class fourth {
    public static void main(String args[]){
        int a=5;
        int b=10;
        System.out.println("Before swapping:"+ a);
        System.out.println("Before swapping:" + b);

        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After swapping:"+ a);
        System.out.println("After swapping:" + b);
    }
}
