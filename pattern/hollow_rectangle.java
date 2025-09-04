package pattern;

import java.util.Scanner;

public class hollow_rectangle {
    public static void printStar(int row, int col){
        for(int i=1; i<=row;i++){
            for(int j=1;j<=col;j++){
                if( i==1 || i==row || j==1 || j==col){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the row:");
        int row=sc.nextInt();
        System.out.print("Enter the Number:");
        int col=sc.nextInt();
        

        printStar(row,col);

    }
    
}
