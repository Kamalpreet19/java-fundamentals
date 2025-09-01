//Write a program to show the difference between static and instance variables
public class thirteenth {
   
    int instanceVar = 19;      
    static int staticVar = 21; 

    public static void main(String[] args) {

       
        thirteenth obj1 = new thirteenth();
        thirteenth obj2 = new thirteenth();

        obj1.instanceVar = 25;   
        obj1.staticVar = 50;    

        
        System.out.println("obj1: instanceVar = " + obj1.instanceVar);
        System.out.println("obj1: staticVar = " + obj1.staticVar);
        System.out.println("obj2: instanceVar = " + obj2.instanceVar);
        System.out.println("obj2: staticVar = " + obj2.staticVar);
    }
}

    
