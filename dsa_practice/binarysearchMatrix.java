package dsa_practice;
import java.util.*;

public class binarysearchMatrix {
    public static void main(String[] args) {
        int [][]arr ={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        System.out.println(Arrays.toString(binarysearch(arr)));
    }
    static int[] binarysearch(int [][]arr){
        int r= 0;
        int target = 6;
        int c= arr.length-1;
        while(r<= arr.length-1 && c>=0){
            if(target ==arr[r][c]){
                return new int[] {r,c};
            }
            else if(target>arr[r][c]){
                r++;
            }
            else{
                c--;
            }
        }
        return new int[]{};
    }
}
 