package overloading;
import java.util.*;
public class prime {

    public static boolean printPrime(int n){
         if(n<=1){
            return false;
         }
         for(int i=2;i<=n-1;i++){
            if(n%i==0){
                
                return false;
            }
         }
         return true;
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        System.out.println(printPrime(n));

    }
    
}
