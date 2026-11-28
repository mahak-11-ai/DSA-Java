package dsa_practice;

public class ceilingofanum {
    public static void main(String[] args) {
        int []arr = {2,3,4,5,9,14,16,18};
        int target = 1;
        System.out.println("Target found at index = "+ceiling(arr,target));
        System.out.println("Target found at index = "+floor(arr,target));
    }
    // return the smallest number in the array >= target
    static int ceiling(int []arr, int target){
        if(target > arr[arr.length-1]){
            return -1;
        }
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid = start+ (end-start)/2;
            if(target>arr[mid]){
                
                start=mid+1;

            }
            else if(target<arr[mid]){
                
                end=mid-1;
            }
            else{
                return mid;
            }
        }
        return start;
    }
    // return the greatest number in the array <= target
    static int floor(int []arr, int target){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid = start+ (end-start)/2;
            if(target>arr[mid]){
                
                start=mid+1;

            }
            else if(target<arr[mid]){
                
                end=mid-1;
            }
            else{
                return mid;
            }
        }
        return end;
    }
}
