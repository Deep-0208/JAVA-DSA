public class SumOfDigit {
    public static void sumOfdigit(int n ){
        int number = n;
        int sum = 0;
        while(number != 0){
            int digit = number % 10;
            sum = sum + digit;
            number /= 10;
        }
        System.out.println(sum);

    }
    public static void main(String[] args) {
        sumOfdigit(1234);
    }
}
