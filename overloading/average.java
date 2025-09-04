package overloading;
import java.util.*;
public class average {
   public static int printAverage(int a, int b, int c){
    int total_average= (a+b+c)/3;
    return total_average;
    
   } 

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of a:");
        int a=sc.nextInt();
        System.out.println("Enter the value of b:");
        int b=sc.nextInt();
        System.out.println("Enter the value of c:");
        int c=sc.nextInt();

        System.out.println("Total average:" +printAverage(a,b,c));

    }
    
}
