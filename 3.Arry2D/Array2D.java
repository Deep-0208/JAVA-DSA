import java.util.Scanner;

public class Array2D {
    public static boolean search(int matrix[][] , int key){
        for(int i=0 ; i<matrix.length ; i++){
            for(int j=0 ; j<matrix[0].length ; j++){
                if(matrix[i][j] == key){
                    System.out.println("Key Found At Index" + "(" + i +"," + j + ")");
                    return true;
                }
            }
        }
        System.out.println("Key Not Found");
        return false;
    }

    public static void min_max(int matrix[][]){
        int largerst = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;

        for(int i=0 ; i<matrix.length ; i++){
            for(int j=0 ; j<matrix[0].length ; j++){
                largerst = Math.max(largerst, matrix[i][j]);
                smallest = Math.min(smallest, matrix[i][j]);
            }
        }

        System.out.println(largerst + " is largerst" + "and " + smallest + " is smallest");
    }
    public static void main(String[] args) {

        int[][] matrix = new int[3][3];
        int n = matrix.length, m = matrix[0].length;

        // taking input
        Scanner sc = new Scanner(System.in);

        // taking input
        System.out.println("Enter " + (n*m) + " elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
            
        // print output
        System.out.println("Matrix is:");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    System.out.print(matrix[i][j] + " ");
                }
                System.out.println();
            }
        search(matrix, 4);
        min_max(matrix);
    }
}
    
