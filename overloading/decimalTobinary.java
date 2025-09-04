package overloading;

import java.util.Scanner;

public class decimalTobinary {
    public static void decTobin(int decNum){
        
        int pow=0;
        int binNum=0;
        while(decNum>0){
            int lastDigit= decNum % 2;
            binNum = binNum + (lastDigit * (int) Math.pow(10,pow));
            pow++;
            decNum= decNum/2;

        }
        System.out.println(binNum);

    }
    public static void main(String args[]){
         Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Decimal number:");
        int n=sc.nextInt();

        decTobin(n);

    }
    
}
