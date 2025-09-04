package overloading;
import java.util.*;
public class rangeinprime {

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


    public static void range(int n){
        for(int i=2;i<=n;i++){
            if(printPrime(i)){
                 System.out.print(i+" ");
            }
           
        }
        System.out.println();
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int n=sc.nextInt();


        range(n);

    }
    
}
