package conditional;
import java.util.*;
public class switch_operator {
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int num= sc.nextInt();
        switch(num){
            case 1: System.out.println("Samosa");
            break;
            case 2: System.out.println("Burger");
            break;
            case 3: System.out.println("Mango shake");
            break;
            default: System.out.println("Uth ja");
        }
    }
    
}
