package Arrays;

public class binarySearch {
    public static int printBinarySearch(int numbers[], int key){
        int start=0;
        int end= numbers.length-1;
        while(start<=end){
            int mid = (start+end)/2;

            if(key==numbers[mid]){ //found
                return mid;
            }
            if(numbers[mid]<key){ //right
                start= mid +1;
            }else{ //left
                end = mid-1;
            }
             
        }
        return -1;
        }
    public static void main(String args[]){
        int numbers[]= {3,15,26,48,52,72,75,85,99};
        int key= 85;
        System.out.println("Index for key is:" + printBinarySearch(numbers,key));
    }
    
}
