package overloading;
import java.util.*;
public class palindromes {
    public static int printPalindrome(int n){
        int reverse=0;
        while(n!=0){
            int last_digit= n % 10;
            reverse= reverse*10 + last_digit;
            n= n / 10;
        }
        return reverse;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Number:");
        int n=sc.nextInt();

        int original=n;
        int reverse=printPalindrome(n);

        if(reverse==n){
            System.out.println("It is palindrome");
        }else{
            System.out.println("It is not Palindrome");
        }
        
        // why calling? reverse: Use a variable if calling it more than once.
        System.out.println(reverse); //also can use printPalindrome(n) but not recommended.

    }
    
}
