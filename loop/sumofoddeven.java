import java.util.Scanner;

public class sumofoddeven {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
       
        int n;
        int choice;
        int evensum=0;
        int oddsum=0;
        

        do{
             System.out.println("Enter the number:");
              n = sc.nextInt();
             
              if(n%2==0){
              evensum = evensum + n;
             }
             else{
            oddsum = oddsum + n;
             }

         System.out.println("choose 1 for yes and 0 for no");
         choice=sc.nextInt();
        }
           while(choice==1);

             System.out.println("Sum of even numbers: "+evensum);
             System.out.println("Sum of odd numbers: " +oddsum);
    
        
       
    
}
}