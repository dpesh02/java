public class nat_sum {
     public static int printSum(int n){
        if(n==0){
            return 1;
        }
        int Snm1 = printSum(n-1);
        int Sn = n + Snm1;
        return Sn;
    }
    public static void main(String args[]){
        int n=5;
        System.out.println(printSum(n));
    }
    
}
