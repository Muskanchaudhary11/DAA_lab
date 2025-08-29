public class Main{
    public static int find(int[] arr , int target){
        int start = 0;
        int end = arr.length-1;
        while(start < end){
            int mid = (start+end)/2;
            if(arr[mid] == target){
                return mid;
            } else if(arr[mid] >= arr[start]){
                if(arr[mid] > target && target >= arr[start]){
                           end = mid-1;
                } else {
                          start = mid+1;
                }
            } else {
               if(arr[mid] < target && target <= arr[end]){
                     start = mid+1;
               } else {
                end = mid-1;
               }
            }
        }
        return -1;
    }
