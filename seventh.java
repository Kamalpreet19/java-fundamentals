//Write a program to print default values of instance variables in a class
public class seventh {
    int number;           
    double decimal;       
    boolean flag;         
    char character;       
    String text;          
    public static void main(String[] args) {
        seventh obj = new seventh();
        System.out.println("Default value of int: " + obj.number);
        System.out.println("Default value of double: " + obj.decimal);
        System.out.println("Default value of boolean: " + obj.flag);
        System.out.println("Default value of char: '" + obj.character + "'");
        System.out.println("Default value of String: " + obj.text);
    }
}

    

