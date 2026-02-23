
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ThreeSum {
    //TC = O(n^3)- BruteForce
    // public static List<List<Integer>> ThreeSum(int arr[]) {
    //     int n = arr.length;
    //     Arrays.sort(arr);//sorted arr
    //     List<List<Integer>> ans = new ArrayList<>(); //list of all possible triplet with sum 0
    //     Set<List<Integer>> s = new HashSet<>(); //remove duplicates

    //     //Check all triplets useing nested loop
    //     for(int i=0 ; i<n-2 ; i++){
    //         for(int j=i+1 ; j<n-1 ; j++){
    //             for(int k=j+1 ; k<n ; k++){
    //                 if(arr[i] + arr[j] + arr[k] == 0){
    //                     //Store as list to avoid duplicates
    //                     s.add(Arrays.asList(arr[i],arr[j],arr[k]));
    //                 }
    //             }
    //         }
    //     }
    //     ans.addAll(s);
    //     return ans;
    // }

    // TC = O(n^2) - Efficient approach with Two Pointers
    public static List<List<Integer>> ThreeSum(int arr[]){
        int n = Integer.MIN_VALUE;
        Arrays.sort(arr);
        List<List<Integer>> ans = new ArrayList<>();
        Set<List<Integer>> s = new HashSet<>();
        
        for(int i=0 ; i<n-2 ; i++){
            int low = i+1;
            int high = n-1;

            while(low < high){
                int sum = arr[i] + arr[low] + arr[high];
                if(sum == 0){
                    //Store as list to avoid duplicates
                    s.add(Arrays.asList(arr[i],arr[low],arr[high]));
                    low++;
                    high--;
                }else if(sum < 0){
                    low++;
                }else{
                    high--;
                }
            }
        }
        //Transfer set elements to final list
        ans.addAll(s);
        return ans;
    }
    public static void main(String[] args) {
        int arr[] = {-1, 0,  1, 2, -1, -4};
        System.out.println(ThreeSum(arr));
    }
}
