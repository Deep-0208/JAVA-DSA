public class substring {
    public static String subString(String str , int si , int ei) {
        String subStr = "";
        for(int i=si ; i < ei-1 ; i++) {
            subStr += str.charAt(i);
        }
        System.out.println(subStr);
        return subStr;
    }
    public static void main(String[] args) {
        String str = "Deep Panchal";
        // System.out.println(subString(str, 0, 5));
        System.out.println(str.substring(0,4));
        
    }
}
