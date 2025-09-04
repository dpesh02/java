package Arrays;

public class largestInArray {
    public static int printLargest(int numbers[]){
        int largest= Integer.MIN_VALUE;
        int smallest= Integer.MAX_VALUE;

        for(int i=0;i<numbers.length;i++){
            if(largest< numbers[i]){
                largest = numbers[i];
            }
            if(smallest>numbers[i]){
                smallest = numbers[i];
            }
        }
        System.out.println("The smallest number is:" + smallest);
        return largest;
    }
    public static void main(String args[]){
        int numbers[]= {9,53,71,1,8,33};
        System.out.println("The largest number is:" + printLargest(numbers));
    }
    
}
