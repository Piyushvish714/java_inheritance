import java.util.*;
public class linearSearch {
    public static int Search (int numbers[], int key){
        for(int i=0;i<numbers.length;i++)
        return i;

    }
    
    public static void main(String[] args) {
        int numbers[] = {2, 5, 7, 8,};
        int key = 2;
        int index = linearSearch(numbers,key);
        if(index == -1){
            System.out.println("Not found");
        }
        else{
            System.out.println("key is at index: "+index);
        }

    }
}
