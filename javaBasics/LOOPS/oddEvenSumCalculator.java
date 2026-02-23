
import java.util.Scanner;

public class oddEvenSumCalculator {
// You want a Java program that reads a set of integers, then prints the sum of even numbers and odd numbers separately.

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int evenSum = 0;
        int oddSum = 0;
        
        while (true) {
            System.out.println("Enter Numbers(enter 0 for stop) : ");
            int n = sc.nextInt();
            if(n == 0){
                break;
            }
            if(n % 2 == 0){
                evenSum += n;
            }
            if(n%2 != 0){
                oddSum += n;
            }
        }
        System.out.println("Odd numbers Sum is :" + oddSum);
        System.out.println("Even numbers Sum is :" + evenSum);

    sc.close();
}
}
