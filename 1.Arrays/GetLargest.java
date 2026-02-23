public class GetLargest {

    public static int getLargest(int numbers[]) {
        // int largest = Integer.MIN_VALUE;

        // for (int i = 0; i < numbers.length; i++) {
        //     if (numbers[i] > largest) {
        //         largest = numbers[i];
        //     }
        // }
        // return largest;

        //Another method

        int largest = numbers[0];

        for(int i=0 ; i<numbers.length; i++){
            if(numbers[i] > largest){
                largest = numbers[i];
            }
        }

        return largest;

    }

    public static int getSmallest(int number[]){
        // int smallest = Integer.MAX_VALUE;

        // for (int i = 0; i < number.length; i++) {

        //     if(number[i] < smallest){
        //         smallest = number[i];
        //     }            
        // }
        // return smallest;

        //Another Method:
        int smallest = number[0];

        for (int i = 0; i < number.length; i++) {
            if(number[i] < smallest){
                smallest = number[i];
            }
        }

        return smallest;
    }

    public static void main(String args[]) {
        int numbers[] = {1, 3, 11 , 6 , 4, 5};

        int largestResult = getLargest(numbers); 
        System.out.println("Largest number is: " + largestResult);

        int smallestResult = getSmallest(numbers); 
        System.out.println("Smallest number is: " + smallestResult);
    }
}
