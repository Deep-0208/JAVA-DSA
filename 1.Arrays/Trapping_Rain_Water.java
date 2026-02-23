// Problem :Given an array of heights, find how much rainwater can be trapped between buildings.

public class Trapping_Rain_Water {
    public static int trapped_water(int hight[]){
        int n = hight.length;
        //calculate left max boundary - array
        int leftMax[] = new int[n];
        leftMax[0] = hight[0];

        for(int i=1 ; i<n ; i++){
            leftMax[i] = Math.max(hight[i], leftMax[i-1]);
        }

        //calculate right max boundary - array
        int rightMax[] = new int[n];
        rightMax[n-1] = hight[n-1];

        for(int i=n-2 ; i>=0 ; i--){
            rightMax[i] = Math.max(hight[i], rightMax[i+1]);
        }

        //loop for determine water level
        int trapped_water= 0;
        for(int i=0 ; i<n ; i++){

            //waterlevel = min(left max bound , right max bound)
            int waterlevel = Math.min(leftMax[i], rightMax[i]); 

            //trapped water level = waterlevel[i] - hight[i]
            trapped_water += waterlevel - hight[i];
        }

        System.out.println(trapped_water);

        return trapped_water;

    } 
    public static void main(String[] args) {
        int hight[] = {4, 2, 0, 6, 3, 2, 5};
        trapped_water(hight);
    }
}
