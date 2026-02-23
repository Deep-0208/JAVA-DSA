import java.util.*;
public class PairSum {
    public static boolean pairsum(ArrayList <Integer> list , int target) {
        int lp = 0;
        int rp = list.size()-1;
        while(rp != lp) {
            if(list.get(lp) + list.get(rp) == target) return true;

            if(list.get(lp) + list.get(rp) > target) {
                rp--;
            }else{
                lp++;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        ArrayList <Integer> list = new ArrayList<>();
        for (int i = 1 ; i < 7; i++) {
            list.add(i);
        }
        int target = 5;
        System.out.println(pairsum(list, target));
    }
}
