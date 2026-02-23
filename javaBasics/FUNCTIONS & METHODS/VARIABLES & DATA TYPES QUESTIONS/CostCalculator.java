import java.util.Scanner;

public class CostCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float pencil = sc.nextFloat();
        float pen = sc.nextFloat(); 
        float eraser = sc.nextFloat();
        float total = pencil + pen + eraser;
        float totalWithGST = total + (total*18)/100;
        System.out.println(totalWithGST);
        sc.close();
    }
}
