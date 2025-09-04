package string;

public class aToz {
    public static void main(String args[]){
        StringBuilder sb = new StringBuilder("DIPESH");
        for(char ch='a';ch<='z';ch++){
            sb.append(ch);
        }
        System.out.println(sb);
    }
    
}
