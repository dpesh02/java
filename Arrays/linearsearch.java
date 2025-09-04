package Arrays;

public class linearsearch {
    public static int printkey(int numbers[], int key){
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]==key){
                return i;
            }
        }
        return -1;

    }
    public static void main(String args[]){
        
        int numbers[]={9,11,34,56,78,87,98};
        int key=87;

        int index= printkey(numbers,key);
        if(index== -1){
          System.out.println("Not found");
        }else{
            System.out.println("key is at index:" +index);
        }
        


    }
    
}
