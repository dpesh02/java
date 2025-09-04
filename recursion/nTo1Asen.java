package recursion;

public class nTo1Asen {
    public static void printAsen(int n){
        
        if(n==1){
            System.out.print(n + " ");
           return;
        }

         printAsen(n-1);
        System.out.print(n +" ");
    }
    public static void main(String args[]){
        int n=10;
        printAsen(n);
    }
    
}
