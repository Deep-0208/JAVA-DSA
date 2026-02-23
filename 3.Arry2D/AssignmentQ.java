
public class AssignmentQ {

    public static int Count7s(int array1[][]) {
        int count = 0;
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1[0].length; j++) {
                if (array1[i][j] == 7) {
                    count++;
                }
            }
        }
        return count;
    }

    public static int sumOf2ndRow(int array2[][]) {
        int sum = 0;
        for (int i = 0; i < array2.length; i++) {
            sum += array2[1][i];
        }
        return sum;
    }

    public static void Transpose(int matrix[][]) {
        int row = matrix.length;
        int col = matrix[0].length;

        int transpose[][] = new int[col][row];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }

        System.out.println("Transpose");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int array1[][] = {{4, 7, 8},
        {8, 8, 7}
        };
        System.out.println("Count to 7 is " + Count7s(array1));

        int array2[][] = {{1, 4, 9}, {11, 4, 3}, {2, 2, 3}};
        System.out.println(sumOf2ndRow(array2));

        int matrix[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        Transpose(matrix);
    }
}
