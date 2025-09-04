package function;

public class BinaryCoefficient {
    public static int printfact(int n){
        int f=1;
        for(int i=1;i<=n;i++){
            f=f*i;  
        }
         return f;
    }


    public static int bincoeff(int n, int r){
        int fact_n= printfact(n);
        int fact_r= printfact(r);
        int fact_nmr= printfact(n-r);

       int total= fact_n/(fact_r*fact_nmr);
        return total;
    }

    public static void main(String args[]){
            System.out.println(bincoeff(5,2));
    }
}
