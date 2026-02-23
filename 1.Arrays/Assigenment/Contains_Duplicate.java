import java.util.*;

public class Contains_Duplicate{
    //TC = O(n^2)
    public static boolean  isDupicate(int arr[]) {
        for(int i=0 ; i<arr.length ; i++){
            for(int j = i+1 ; j<arr.length ; j++){
                // System.out.print("(" + arr[i] + "," + arr[j] + ")");
                // System.out.println();
                if(arr[i] == arr[j]){
                    return true;
                }
            }
        }
        return false;
    }

    //TC = O(n)
    public static boolean containsDuplicate(int arr[]) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0 ; i<arr.length ; i++) {
            if(set.contains(arr[i])) {
                return true;
            }else{
                set.add(arr[i]);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,};
        System.out.println(containsDuplicate(arr));
    }
}