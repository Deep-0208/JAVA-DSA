public class SearchRotatedSortedArray {
    public static int SearchRotatedSortedArray(int arr[] , int target) {
        int n = arr.length;
        int start = 0 , end = n-1;
        while (start <= end) {
            int mid = (start+end)/2;
            
            //case 1: Target Found:
            if(arr[mid] == target){
                return mid;
            }

            //Case 2: left half is sorted
            if(arr[start] <= arr[mid]){//checking left are is sorted or not 
                if(arr[start] <= target && target<arr[mid]){
                    end = mid-1;
                }else{
                    start = mid + 1;
                }
            }
            //Case 3 : right half is sorted
            else{
                if(arr[mid] > target && target <= arr[end]){
                    start= mid +1;
                }else{
                    end = mid -1;
                }
            }
        }
        return -1; 
    }

    
     

    public static void main(String[] args) {
        int arr[] = {4,  5, 6, 7, 0, 1, 2};
        System.out.println(SearchRotatedSortedArray(arr, 3));
    }
}
