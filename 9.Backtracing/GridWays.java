public class GridWays {
    public static int countGridWays(int i, int j, int n, int m) {
         // destination reached 
        if(i == n-1 && j == m-1) {
            return 1;
        }
        // out of boundary
        else if(i == n || j == n) {
            return 0;
        }

        int w1 = countGridWays(i, j+1, n, m); //down
        int w2 = countGridWays(i+1, j, n, m); //right

        return w1+w2;
    }
    public static void main(String[] args) {
        int n=3 , m=3;
        System.out.println(countGridWays(0, 0, n, m));
    }
}
