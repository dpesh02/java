package sorting_arrays;

import java.util.Arrays;
import java.util.Collections;

public class descendToAscend {
    
    public static void main(String args[]){
        Integer arr[]={7,1,5,2,3};
        Arrays.sort(arr, Collections.reverseOrder());
        System.out.println(Arrays.toString(arr));


    }
}
