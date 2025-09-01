//Write a program to check if a long value can be stored in a float variable and display the result
public class nineteenth {
    public static void main(String[] args) {

        long num = 123456789123456L;   
        float f = num;                

        System.out.println("Long value: " + num);
        System.out.println("Float value: " + f);

        if ((long) f == num) {
            System.out.println("Long value fits in float.");
        } else {
            System.out.println("Long value cannot be stored accurately in float.");
        }
    }
}

    

