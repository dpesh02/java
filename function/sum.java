package function;
import java.util.*;
public class sum {
    
    public static void printSum(int a, int b){
        int sum=a+b;
        System.out.println("Sum is:" +sum);
        return;
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a value:");
         int a=sc.nextInt();

         System.out.print("Enter b value:");
        int b=sc.nextInt();
        
        printSum(a,b);

    }
    
}
