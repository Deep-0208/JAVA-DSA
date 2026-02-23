

public class FindPermutations {
    // TC = n*n!
    public static void FindPermutations(String str , String ans) {
        if(str.length() == 0) {
            System.out.println(ans);
            return;
        }
        for(int i=0 ; i<str.length(); i++) {
            char currCh = str.charAt(i);
            // "abcde" = "ab" + "de"
            String newStr = str.substring(0,i) + str.substring(i+1);
            FindPermutations(newStr, ans+currCh); 
        }
    }
    public static void main(String[] args) {
        String str = "abc";
        FindPermutations(str, "");
        
    }
}
