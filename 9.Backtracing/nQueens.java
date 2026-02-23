public class nQueens {
    public static void nQueens(char bord[][],int row){
    if(row == bord.length) {
        printBord(bord);
        count++;
        return;
    }
    for (int col = 0; col < bord.length; col++) {
        if(isSafe(bord, row, col)){
            bord[row][col] = 'Q';
            nQueens(bord, row+1);
            bord[row][col] = 'X';
        }
    }
}

public static boolean isSafe(char bord[][],int row, int col){
    //vertical up
    for (int i = row-1; i >=0; i--) {
        if(bord[i][col] == 'Q') return false;
    }

    //left diagonal
    for(int i=row-1,j=col-1 ; i>=0 && j>=0 ; i--,j--) {
        if(bord[i][j] == 'Q') return false;
    }
    
    for(int i=row-1,j=col+1 ; i>=0 && j < bord.length ; i--,j++) {
        if(bord[i][j] == 'Q') return false;
    }
    return true;

    }

public static void printBord(char bord[][]) {
    System.out.println("-----chess bord-----");
        for (int i = 0; i < bord.length; i++) {
            for (int j = 0; j < bord.length; j++) {
                System.out.print(bord[i][j] + " "); 
            }
            System.out.println();
        }
    }

static int count = 0;
public static void main(String[] args) {
    int n = 020;
    char bord[][] = new char[n][n];

    // Initailize
    for (int row = 0; row < n; row++) {
        for (int col = 0; col < n; col++) {
            bord[row][col] = 'X';
        }
    }

        nQueens(bord,0);
        System.out.println("total way to solve n queens is " + count );
        }
    }
