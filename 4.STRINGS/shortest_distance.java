public class shortest_distance {
    public static float shortest_distance(String str) {
        int x = 0 , y = 0;
        for(int i=0 ; i<str.length(); i++) {
            char character = str.charAt(i);

            switch (character) {
                case 'N':
                    y++;
                    break;
                case 'S':
                    y--;
                    break;
                case 'W':
                    x--;
                    break;
                case 'E':
                    x++;
                    break;
                default:
                    break;
            }
            
        }
        System.out.println("(" + x + "," + y + ")");
        int X2 = x*x;
        int Y2 = y*y;
        return (float)Math.sqrt(X2 + Y2);
    }
    public static void main(String[] args) {
        String distance = "WNEENESENNN";
        System.out.println(shortest_distance(distance));
    }
}
