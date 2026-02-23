    import java.util.Scanner;

    public class AdvancePattern {

        public static void hollowRectangle(int totRow , int totCol){
            if (totRow <= 0 || totCol <= 0) {
                System.out.println("Invalid dimensions!");
                return;
            }
            for(int i=1 ; i <= totRow ; i++){
                for(int j =1 ; j <= totCol ; j++){
                    if(i == 1 || i == totRow || j == 1 || j == totCol){
                        System.out.print("*");
                    }else{
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }

        public static void invertedRotatedHalfPyramid(int n ){
            for(int i=1 ; i <= n ; i++){
                for(int j=1 ; j<= n-i ; j++){
                    System.out.print(" ");
                }
                for(int j=1 ; j<=i ; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        public static void invertedHalfPyramid(int n){
            for(int i=1 ; i <=n ; i++){
            for(int j=1 ; j<=(n-i+1) ; j++){
                System.out.print(j + " ");
            }
            System.out.println();
            }
        }

        public static void floydsTriangle(int n){
            int counter = 1;
            for(int i=1 ; i<=n ; i++){
                for(int j=1  ; j<=i ; j++){
                    System.out.print(counter + " ");
                    counter++;
                }
                System.out.println();
            }
        }

        public static void triangle01(int n) {
            for(int i=1 ; i<=n ; i++){
                for(int j=1 ; j<=i ; j++){
                    if((i+j)%2==0){
                        System.out.print("1 ");
                    }else{
                        System.out.print("0 ");
                    }
                }
                System.out.println();
            }
        }

        public static void butterfly(int n) {
            // Upper half
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= i; j++) {
                    System.out.print("*");
                }
                for (int space = 1; space <= 2 * (n - i); space++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= i; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }

            // Lower half
            for (int i = n; i >= 1; i--) {
                for (int j = 1; j <= i; j++) {
                    System.out.print("*");
                }
                for (int space = 1; space <= 2 * (n - i); space++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= i; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        public static void solidRhombus(int n) {
            for(int i=1 ; i<=n ; i++){
                for(int j=1 ; j<=(n-i) ; j++){
                    System.out.print(" ");
                }
                for(int j=1 ; j<=n ; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        public static void hollowRhombus(int n ) {
            for(int i=1; i<=n ; i++){
                for(int j=1 ; j<=(n-i); j++){
                    System.out.print(" ");
                }
                for(int j=1 ; j<=n ; j++){
                    if(i==1 || i==n || j==1 || j==n){
                        System.out.print("*");
                    }else{
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }

        public static void diamond(int n ){
            //upper half
            for(int i=0 ; i<n ; i++){
                for(int space=1 ; space<=n-i-1 ; space++){
                    System.out.print(" ");
                }
                for(int star=1 ; star<=(2*i)+1 ; star++){
                    System.out.print("*");
                }
                System.out.println();
            }
            //lower half
            for(int i=0 ; i<n ; i++){
                for(int space=1 ; space<=i ; space++){
                    System.out.print(" ");
                }
                for(int star=1 ; star<=(2*n)-((2*i)+1) ; star++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        public static void bestDiamond(int n){
            for(int i=1 ; i<=n ; i++){
                for(int space=1 ; space<= n-i ; space++){
                    System.out.print(" ");
                }
                for(int star=1 ; star<=(2*i)-1 ; star++){
                    System.out.print("*");
                }
                System.out.println();
            }
            for(int i=n ; i>=1 ; i--){
                for(int space=1 ; space<= n-i ; space++){
                    System.out.print(" ");
                }
                for(int star=1 ; star<=(2*i)-1 ; star++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Choose a pattern:");
            System.out.println("1. Hollow Rectangle");
            System.out.println("2. Inverted Rotated Half Pyramid");
            System.out.println("3. Inverted Half Pyramid (Numbers)");
            System.out.println("4. Floyd's Triangle");
            System.out.println("5. Triangle 0-1");
            System.out.println("6. Butterfly");
            System.out.println("7. Solid Rhombus");
            System.out.println("8. Hollow Rhombus");
            System.out.println("9. Diamond");
            System.out.println("10. Best Diamond");
            int choice = sc.nextInt();

            switch(choice) {
                case 1: hollowRectangle(5, 4); break;
                case 2: invertedRotatedHalfPyramid(4); break;
                case 3: invertedHalfPyramid(5); break;
                case 4: floydsTriangle(5); break;
                case 5: triangle01(5); break;
                case 6: butterfly(10); break;
                case 7: solidRhombus(5); break;
                case 8: hollowRhombus(5); break;
                case 9: diamond(4); break;
                case 10: bestDiamond(4); break;
                default: System.out.println("Invalid choice!");
            }
            sc.close();
        }
    }
