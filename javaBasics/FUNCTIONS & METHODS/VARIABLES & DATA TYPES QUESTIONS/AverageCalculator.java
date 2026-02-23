import java.util.Scanner;

public class AverageCalculator  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Float a = sc.nextFloat();
        Float b = sc.nextFloat();
        Float c = sc.nextFloat();

        float avg = (a+b+c)/3.0f;
        System.out.println(avg);
        sc.close();

    }
}
