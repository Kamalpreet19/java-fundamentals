//Write a program to swap two variables using third variable 
public class third {
    public static void main(String args[]){
        int a=15;
        int b=19;
        int temp;
        System.out.println("Before swapping value of a="+ a);
        System.out.println("Before swapping value of b="+ b);


        temp=a;
        a=b;
        b=temp;
        System.out.println("After swapping value of a="+ a);
        System.out.println("After swapping value of b="+ b);

    }
}
