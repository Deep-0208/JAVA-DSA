import java.util.*;

public class Container_With_Most_Water {
    // TC = O(n^2)
    public static int storeWater(ArrayList<Integer> hights) {
        int maxWater = 0;
        for (int i = 0; i < hights.size(); i++) {
            for (int j = i+1; j < hights.size(); j++) {
                int width = j-i;
                int hight = Math.min(hights.get(i), hights.get(j));
                int water = width*hight;
                maxWater = Math.max(water, maxWater);
            }
        }
        return maxWater;
    }

    public static int Approch2(ArrayList<Integer> hights) {
        int lp = 0;
        int rp = hights.size()-1;
        int maxWater = 0;

        while(lp < rp ) {
            //calculate water area
            int width = rp - lp;
            int hight = Math.min(hights.get(lp), hights.get(rp));
            int water = width*hight;
            maxWater = Math.max(water, maxWater);
            //update pointer
            if(hights.get(lp) < hights.get(rp)) {
                lp++;
            }else{
                rp--;
            }
        }
        return maxWater;
    }
    public static void main(String[] args) {
        ArrayList <Integer> hights=new ArrayList<>();
        Integer arr[] = {1,8,6,2,5,4,8,3,7};
        hights.addAll(Arrays.asList(arr));
        
        System.out.println(Approch2(hights));
        
    }
}
