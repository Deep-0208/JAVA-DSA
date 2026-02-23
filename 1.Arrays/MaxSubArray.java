public class MaxSubArray{
    //TC = O(n^3)
    public static void maxSubArray1(int numbers[]){
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE ;

        for(int i=0 ; i<numbers.length ; i++){
            int start = i;
            for(int j=i ; j<numbers.length ; j++){
                int end = j;
                currSum = 0;
                for(int k=start ; k<=end ; k++){
                    currSum += numbers[k];
                    System.out.print(numbers[k] + " ");
                }
                if(currSum > maxSum){
                    maxSum = currSum;
                }
                System.out.print("=" + currSum);
                System.out.println();
            }
            System.out.println();  
        }
        System.out.println("Max sum of subArray is " + maxSum);
    }

    //TC = o(n^2)
    public static void MaxSubArray_Prefixsum(int numbers[]){
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int prefixArr[] = new int [numbers.length];

        //calculate prefix array
        prefixArr[0] = numbers[0];
        for(int i=1 ; i<numbers.length; i++){
            prefixArr[i] = prefixArr[i-1] + numbers[i];
        }

        for(int i=0; i<numbers.length; i++){
            int start = i;
            for(int j=0; j<numbers.length; j++){
                int end = j;
                currSum = start == 0 ? prefixArr[end] : prefixArr[end] - prefixArr[start-1];
                if(currSum > maxSum){
                    maxSum = currSum;
                }
                System.out.print("=" + currSum);
                System.out.println();
            }
        }
        System.out.println("Max Sum Of SubArray : " + maxSum);
    }

    //TC = O(n)
    public static void maxSubArray_kadanes(int numbers[]) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for(int i=0 ; i<numbers.length ; i++){
            currSum = currSum + numbers[i];
            if(currSum < 0){
                currSum = 0;
            }
            maxSum = Math.max(currSum, maxSum);

            //if in array all elemets are negative and ask for smallets element than do this
            /*
             - smalletst number = max-integer...
             - useing loop find smallest number and update in "samallest number".
             */
        }
        System.out.println("Max Sum Of SubArray : " + maxSum);
    }

    public static void main(String[] args) {
        int numbers[] = {2,4,6,8,10};
        int numbers2[] = {-2 , -3, 4, -1, -2, 1, 5, -3};
        maxSubArray1(numbers);
        MaxSubArray_Prefixsum(numbers);
        maxSubArray_kadanes(numbers2);
    }
}