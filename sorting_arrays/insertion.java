package sorting_arrays;

public class insertion {
    public static void printInsertionSort(int arr[]){
        for(int i=1;i<arr.length;i++){
           int curr=arr[i];
           int prev=i-1;
           while(prev>=0 && arr[prev] > curr){
            arr[prev+1]=arr[prev];
            prev--;
           }
           arr[prev+1]=curr;
    }
}
public static void printSorting(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
           System.out.println();
    }
    public static void main(String args[]){
        int arr[]={4,2,6,8,5};
        printInsertionSort(arr);
        printSorting(arr);

    }
    
}
