package overloading;

public class sum {
    public static int printsum(int a, int b){
        int s =a+b;
        return s;
    }

    public static int printsum(int a, int b , int c){
        int s=a+b+c;
        return s;
    }
    public static void main(String args[]){
        System.out.println(printsum(7,8));
        System.out.println(printsum(2,3,4));

    }
    
}
