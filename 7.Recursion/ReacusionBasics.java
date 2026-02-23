public class ReacusionBasics {
    public static void printDec(int n) {
        if(n == 1){
            System.out.println(1);
            return;
        }

        System.out.println(n + " ");
        printDec(n-1);
    }

    public static void printInc(int n) {
        if(n == 1){
            System  .out.println(1);
            return;
        }
        printInc(n-1);
        System.out.println(n + " ");
    }

    public static int sumOfn(int n) {
        if(n == 1) 
            return 1;
        else
            return n + sumOfn(n-1);
    }

    public static boolean isSorted(int arr[] , int i) {
        if(i == arr.length-1) {
            return true;
        }
        if(arr[i] > arr[i+1]) {
            return false;
        }

        return isSorted(arr, i+1);
    }

    public static int fibonacci(int n){
        if(n == 0 || n == 1) return n;

        return fibonacci(n-1) + fibonacci(n-2);
    }

    public static int firstOccurence(int arr[] , int key , int i) {
        if(i == arr.length) return -1;

        if(arr[i] == key) {
            return i;
        }

        return firstOccurence(arr, key, i+1);
    }

    public static int lastOccurence(int arr[] , int key , int i) {
        if(i == 0) return -1;

        if(arr[i] == key) {
            return i;
        }

        return firstOccurence(arr, key, i-1);
    }

    public static int power(int x , int n) {
        if(n == 0) return 1;
        return x * power(x , n-1);  
    }

    public static int optimizedPower(int x , int n) {

        if(n == 0 ) return 1;
        int halPower = optimizedPower(x, n/2);
        int halPowerSq =  halPower * halPower;
        // n is odd 
        if(n % 2 != 0) {
            return x * halPowerSq;
        }

        return halPowerSq;
    }

    public static void removeDuplicates(String str , StringBuilder newStr , int idx , boolean map[]) {
        if(idx == str.length()) {
            System.out.println(newStr);
            return;
        }

        char currChar = str.charAt(idx);
        if(map[currChar-'a'] == true) {
            //duplicate
            removeDuplicates(str, newStr, idx+1, map);
        } else {
            map[currChar-'a'] = true;
            removeDuplicates(str, newStr.append(currChar), idx+1, map);
        }
    }

    public static int friend_pairing(int n) {
        if(n == 1 || n == 2) {
            return n;
        }

        // choice

        //->for single
        int fnm1 = friend_pairing(n-1);

        //->for pair
        int fnm2 = friend_pairing(n-2);
        int pairWays = (n-1) * fnm2;

        int totalWays = fnm1 + pairWays;
        return totalWays;
    }

    public static void printBinStrings(int n , int lastplace , String str) {
        if(n==0) {
            System.out.println(str);
            return;
        }
 
        printBinStrings(n-1, 0, str+"0");
        if(lastplace == 0) {
            printBinStrings(n-1, 1, str+"1");
        }
    }
    public static void main(String[] args) {
        // System.out.println(fibonacci(5));
        int arr[] = {1,2,8,4};
        // System.out.println(isSorted(arr, 0));
        // System.out.println(lastOccurence(arr, 5, arr.length-1));
        // System.out.println(power(2, 10));
        // System.out.println(tilingProblem(4));
        // String str = "appnaacollegee";
        // StringBuilder newStr = new StringBuilder();
        // int idx = 0;
        // boolean map[] = new boolean[26];
        // removeDuplicates(str, newStr, idx, map);
        // System.out.println(friend_pairing(3));
        printBinStrings(3, 0, "");
    }    
}
