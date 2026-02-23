
import java.util.Scanner;

public class isPowerOfTwo {
    public static boolean isPowerOfTwo(int n) {
        return (n&(n-1)) == 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number : ");
        int n = sc.nextInt();
    }
}
