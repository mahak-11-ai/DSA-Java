package dsa_practice;

public class findInAMountain {
    public static void main(String[] args) {
        int []arr = {0,1,3,4,5,4,2,1};
        int target = 3;
        System.out.println(Mountain(arr,target));
    }
    static int Mountain(int []arr, int target){
        int peak = peakIndexInMountainArray(arr);
        // finds the target element index which is 2 the target is 3 which is less than peak 5
        // the increasing part
        int res = BinarySearch(arr, target, 0, peak);
        if(res == -1){
            // if the target was greater than peak this finds the target index
            // the decreasing part
            res = BinarySearch(arr, target, peak+1, arr.length-1);
        }
        return res;
    }
    // finds the peak element of the array that is 5 here
    static  int peakIndexInMountainArray(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while(start < end){
            int mid = start + (end-start)/2;
            if(arr[mid]>arr[mid+1]){
                end = mid;
            }
            else{
                start = mid+1;
            }
        }
        return end;
    }
    // does agnostic search in array because its a bitonic array having sorted numbers in increasing order then in decreasing order
    static int BinarySearch(int []arr, int target, int start, int end){
        
        boolean isAsc = arr[start]<arr[end];
       
        while(start<=end){
            int mid = start+ (end-start)/2;
             if(arr[mid]==target){
                return mid;
             }
            if(isAsc){
                if(target>arr[mid]){
                   start=mid+1;
                }
                else if(target<arr[mid]){
                  
                   end=mid-1;
                }
            }else{
                 if(target>arr[mid]){
                   end=mid-1;

                 }
                 else if(target<arr[mid]){
                   start=mid+1;
                 }
            }
            
        }
        return -1;
    }
    
    
}
