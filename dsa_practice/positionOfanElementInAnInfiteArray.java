package dsa_practice;

public class positionOfanElementInAnInfiteArray {
    public static void main(String[] args) {
        int arr[] = {3, 5, 7, 9, 10, 90, 100, 130, 140, 160, 170};
        int target = 10;
        System.out.println(ans(arr,target));
    }
    static int ans(int arr[], int target){
        // first find the range
        // first start with te box of 2
        int start = 0;
        int end = 1;

        // condition for the target to lie in the range
        while(target > arr[end]){
            int temp = end+1; // this is my new start
            // double the box value
            // end = previous end + sixeofbox * 2
            end = end+(end-start+1)*2; // using temp becus we need the old value of start
            start = temp;
        }
        return binary(arr, target, start,end);
    }
    static int binary(int arr[], int target, int start, int end){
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
        return -1;
    }
    
}
