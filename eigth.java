//write a program to demonstrate implicit and explicit type casting
public class eigth {
    public static void main(String[] args) {

        int a = 19;                
        double d = a;      
        System.out.println("Integer value: " + a);
        System.out.println("Double value (after implicit casting): " + d);

     
        double dd = 19.23;               
        int i = (int) dd;                
        System.out.println("Double value: " + dd);
        System.out.println("Integer value (after explicit casting): " + i);
    }
}

