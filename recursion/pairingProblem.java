package recursion;

public class pairingProblem {
    public static int friendPairing(int n){
        if (n==1 || n==2){
            return n;
        }
        // single choice
        int fnm1 = friendPairing(n-1);
        // pair choice
        int fnm2 = friendPairing(n-2);
        int pairway = (n-1) * fnm2;
        //total_way
        int total_way = fnm1 + pairway;
        return total_way;
    }
    public static void main(String args[]){
        System.out.println(friendPairing(3));

    }
    
}
