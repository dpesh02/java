import java.util.Scanner;

public class itemcost {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        float pencil = sc.nextFloat();
        float pen = sc.nextFloat();
        float eraser = sc.nextFloat();
        
        float total_cost= pencil+pen+eraser;
        System.out.println("total cost:" +total_cost);

        //gst 
        float gst= 0.18f * total_cost;
        float total_with_gst= gst + total_cost;
        System.out.println("GST:" +gst);
        System.out.println("total cost with gst:" +total_with_gst);

    } 
    
}
