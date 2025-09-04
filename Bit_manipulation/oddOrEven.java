package Bit_manipulation;

import java.util.Scanner;

public class oddOrEven {
    public static void printOddEven(int n){
        int Bitmask = 1;
        if((n & Bitmask)==0){
            System.out.println("Even number");
        }
        else{
            System.out.println("Odd number");
        }

    }
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();

        printOddEven(n);
        

    }
    
}
