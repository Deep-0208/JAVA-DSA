import java.util.Scanner;

public class FunctionPractice {

    // Method to calculate sum
    public static int sum(int a, int b) {
        int sum = a + b;
        System.out.println("Sum is " + sum);
        return sum;
    }

    // Method to calculate multiplication
    public static int multi(int a, int b) {
        int multiplication = a * b;
        System.out.println("Multiplication is " + multiplication);
        return multiplication;
    }

    // Method to calculate factorial
    public static int factorial(int a) {
        int fact = 1;
        for (int i = 1; i <= a; i++) {
            fact *= i;
        }
        return fact;
    }

    // Method to calculate binomial coefficient (nCr)
    public static int binomialCoefficient(int n, int r) {
        int n_fact = factorial(n);
        int r_fact = factorial(r);
        int n_r_fact = factorial(n - r);

        int binomialCoefficient = n_fact / (r_fact * n_r_fact);
        return binomialCoefficient;
    }

    public static boolean isPrime(int n){
        boolean isPrime = true;
        if(n < 2){
            isPrime = true;
        }

        if(n > 2){
            for(int i = 2 ; i<=(n-1) ; i++){
                if (n % i == 0){
                    isPrime = false;
                    break;
                }

            }
        }
        return isPrime;
    }

    public static void PrimeRange(int n){
        for (int i = 2; i < n; i++) {
            if(isPrime(i)){
                System.out.print(i + " ");
            }
        }
    }

    public static void BinToDecimal(int n ){
        int binNum = n;
        int Mynum = n;
        int decimal = 0;
        int pow = 0;
        while (binNum > 0) {
            int lastdigit = binNum % 10;
            decimal = decimal + (lastdigit*(int)Math.pow(2, pow));
            pow++;
            binNum = binNum/10;
        }
        System.out.println("Decimal of " + Mynum + " is " + decimal );
    }

    public static void DecimalToBinary(int n){
        int decimal = n;
        int binary = 0;
        int pow = 0;
        while(decimal > 0){
            int r = decimal % 2;
            binary = binary + (r*(int)Math.pow(10, pow));
            pow++;
            decimal /= 2;
        }
        System.out.println("The Binary Of " + decimal + binary);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Example: sum, multiplication, factorial
        // System.out.print("Enter first number: ");
        // int a = sc.nextInt();

        // System.out.print("Enter second number: ");
        // int b = sc.nextInt();

        // sum(a, b);
        // multi(a, b);
        // System.out.println("Factorial of " + a + " is " + factorial(a));

        // // Binomial coefficient
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        // System.out.print("Enter r: ");
        // int r = sc.nextInt();

        // System.out.println("Binomial Coefficient (nCr) is " + binomialCoefficient(n, r));

        //Check if number is prime or not
        // PrimeRange(n);

        //Convert Binary to decimal
        // BinToDecimal(n);

        //Convert Decimal To Binary
        DecimalToBinary(n);

        sc.close();
    }

}
