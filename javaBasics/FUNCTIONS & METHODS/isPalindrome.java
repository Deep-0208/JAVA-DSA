public class isPalindrome {
    public static boolean isPalindrome(int n){
        int original = n;
        int reverse = 0;
        while (n != 0) { 
            int digit = n % 10;
            reverse = digit + reverse*10;
            n /= 10;
        }

        if(original == reverse){return  true;}
        return false;
    }
    public static void main(String[] args) {
        System.out.println(isPalindrome(1211));
    }
}
