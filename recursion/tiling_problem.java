package recursion;

public class tiling_problem {
    public static int printTiling(int n){
      //base case
    if(n==0 || n==1){
        return 1;
    }
    //kaam
    //vertical choice
    int fnm1= printTiling(n-1);
    
    //horizontal choice
    int fnm2 = printTiling(n-2);

    int total_way = fnm1 + fnm2;
    return total_way;
    }
    
    public static void main(String args[]){

        System.out.println(printTiling(5));
    }
    
}
