import java.util.Scanner;

public class SquareCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float a = sc.nextFloat();
        float sqr = a*a;
        System.out.println(sqr);
        sc.close();
    }
}