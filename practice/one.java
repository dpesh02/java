package practice;
import java.util.*;

public class one {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int n = sc.nextInt();

        for(int i=1; i<=n;i++){
            if(n%i==0){
                System.out.println("is not prime");
            }else{
                System.out.println("is prime");
            }
        }

    }
    
}
