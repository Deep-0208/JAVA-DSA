
import java.util.*;

public class isAnagrams {
    //TC = O(n*logn) , SC = O(1)
    public static boolean isAnagrams(String str1, String str2) {

        //convert both the strings into char array
        char arr1[] = str1.toLowerCase().toCharArray();
        char arr2[] = str2.toLowerCase().toCharArray();

        //sort both arrays
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        //compare sorted arrays
        return Arrays.equals(arr1, arr2);
    }

    //TC = O(n) SC = O(n)
    public static boolean isAnagrams_map(String s1, String s2) {
        if(s1.length() != s2.length()) return false;

        HashMap <Character,Integer> m1 = new HashMap<>();
        HashMap <Character,Integer> m2 = new HashMap<>();

        for(int i=0 ; i<s1.length(); i++){
            m1.put(s1.charAt(i), m1.getOrDefault(s1.charAt(i), 0)+1);
            m2.put(s2.charAt(i), m2.getOrDefault(s2.charAt(i), 0)+1);
        }
        return m1.equals(m2);
    }

    public static boolean isAnagrams_efficeint(String s1,String s2) {
        int count[] = new int[26];
        int n1 = s1.length();
        int n2 = s2.length();

        if(n1 != n2 ) return false;

        for(int i=0 ; i<n1 ; i++) {
            count[s1.charAt(i)-'a'] ++;
            count[s2.charAt(i)-'a'] --;
        }

        for(int i=0 ; i<n1 ; i++){
            if(count[i] != 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //input two strings
        System.out.println("Enter first string");
        String str1 = sc.nextLine();
        
        System.out.println("Enter second string");
        String str2 = sc.nextLine();

        System.out.println(isAnagrams_efficeint(str1, str2));
        sc.close();
    }
}
