import java.util.*;
public class maxNum {
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(5);
        list.add(8);
        list.add(16);
        list.add(9);

        int max = Integer.MIN_VALUE;
        for(int i=0;i<list.size();i++){
            if( max< list.get(i)){
                max = list.get(i);
            }
        }
        System.out.println("Max element is:" + max);
    }
    
}
