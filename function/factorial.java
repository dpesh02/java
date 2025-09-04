package function;

public class factorial {
    public static int printfact(int n){
        int f=1;
        for(int i=1;i<=n;i++){
            f=f*i;  
        }
         return f;
    }
    public static void main(String args[]){
            int f= printfact(4);
            System.out.println(f);
    }
    
}
