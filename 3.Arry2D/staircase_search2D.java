public class staircase_search2D {

    //this is for (0,m-1)
    public static boolean staircase_search(int matrix[][],int key) {
        int row = 0 , col = matrix[0].length-1;

        while(row < matrix.length && col >= 0) {
            if(matrix[row][col] == key){
                System.out.println("Key found at index (" + row + "," + col + ")");
                return true;
            }
            else if(matrix[row][col] > key ) {
                col--;
            }else{
                row++;
            }
        }
        System.out.println("Key not found");
        return false;
    }

    //this is for (n-1,0)
    public static boolean staircase_search_2(int matrix[][] , int key) {
        int row = matrix.length-1 , col = 0;

        while(row >=0 && col < matrix.length){
            if(matrix[row][col] == key){
                System.out.println("Key found at index (" + row + "," + col + ")");
                return true;
            }
            else if(matrix[row][col] > key) {
                row--;
            }
            else{
                col++;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int matrix[][] = {{10,20,30,40},
                          {15,25,35,45},
                          {27,29,37,48},
                          {32,33,39,50},};
        
        staircase_search    (matrix, 37);
        // staircase_search_2(matrix, 37);
    }
}
