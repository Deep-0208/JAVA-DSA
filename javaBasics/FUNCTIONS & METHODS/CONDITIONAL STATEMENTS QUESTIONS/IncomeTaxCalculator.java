import java.util.Scanner;

public class IncomeTaxCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float income = sc.nextFloat();

        float tax20 = (float) (income*(0.2));
        float tax30 = (float) (income*(0.3));

        if(income < 500000){
            System.out.println("NO TAX");
        }
        else if(income > 500000 && income < 1000000){
            System.out.println("Total Income Of tax is:" + (tax20));
        }
        else {
            System.out.println("Total Income of Tax is :" + (tax30));
        }
        sc.close();
    }
}