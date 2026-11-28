package dsa_practice;
import java.util.*;

public class binary {
    public static void main(String[] args) {
        int []arr = {2,3,4,5};
        int target = 4;
        int low = 0;
        int high = arr.length-1;
        for(; low<=high;){
            int mid = low+ (high-low)/2;
            if(target>arr[mid]){
                low= mid+1;
            }
            else if(target<arr[mid]){
                high = mid-1;
            }
            else{
                System.out.println("Target found at = "+ mid);
                break;
            }
        }

    }
    
}
