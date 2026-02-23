public class AssignmnetQuestions {
     // Array to map digits to words
    static String[] words = {"zero", "one", "two", "three", "four","five", "six", "seven", "eight", "nine"};

    public static void RecursiveRanger(int arr[], int key, int idx) {
        // base case: stop when index goes beyond array
        if(idx >= arr.length){
            return;
        }

        // if current element matches the key, print its index
        if(arr[idx] == key) {
            System.out.print(idx + " ");
        }

        // recursive call for next index
        RecursiveRanger(arr, key, idx + 1);
    }

    public static void numberToWords(int n) {
        //base case 
        if(n == 0) {
            return;
        }

        //get last digit
        int lastdigit = n % 10;

        //remove last digit
        int newNumber = n/10;

        numberToWords(newNumber);   
        System.out.print(words[lastdigit] + " ");

    }

    public static int lengthOfString(String str) {
        //base case
        if(str.equals("")) return 0;

        return 1 + lengthOfString(str.substring(1));
    }

    public static int countSubstring(String str , int start , int end) {
        //base case
        if(start > end ) {
            return 0;
        }

        int count = 0;
        for(int i=start ; i<=end ; i++) {
            if(str.charAt(start) == str.charAt(i)) {
                count++;
            }
        }
        return count + countSubstring(str, start+1, end);
    }

    public static void towerOfHonai(int n , String source , String helper , String destination) {
        if(n == 1) {
            System.out.println("transfer disk " + n + " from " + source + " to " + destination);
            return;
        }

        towerOfHonai(n-1, source, destination, helper);
        System.out.println("transfer disk " + n + " from " + source + " to " + destination);
        towerOfHonai(n-1, helper, source, destination);
    }

    public static void printrevStr(String str , int idx) {
        if(idx == 0) {
            System.out.println(str.charAt(idx));
            return;
        }
        System.out.print(str.charAt(idx));
        printrevStr(str, idx-1);
    }

    public static void main(String[] args) {
        // int arr[] = {3, 2, 4, 5, 6, 2, 7, 2, 2};
        // RecursiveRanger(arr, 2, 1);

        // numberToWords(82095295);
        // System.out.println(lengthOfString("abcsd"));
        
        // String str = "abcab";
        // System.out.println(countSubstring(str, 0, str.length()-1));
        // towerOfHonai(4, "source", "helper", "destination");
        printrevStr("abcd", 3);
    }
}
