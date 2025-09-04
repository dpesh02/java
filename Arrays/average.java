package Arrays;
import java.util.*;
public class average {
    public static void main(String args[]){
        int marks[] = new int[100];

        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the physics mark:");
        marks[0]=sc.nextInt();
        System.out.println("Enter the chemistry mark:");
        marks[1]=sc.nextInt();
        System.out.println("Enter the math mark:");
        marks[2]=sc.nextInt();

        //System.out.println(marks[0]);
        //System.out.println(marks[1]);
        //System.out.println(marks[2]);

        int avg_per= (marks[0]+marks[1]+marks[2])/3;
        System.out.println("The Avg_percentage is:" +avg_per + "%");
    }
    
}
