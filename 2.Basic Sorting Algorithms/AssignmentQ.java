public class AssignmentQ {

    public static void BubbleSort(int arr[]) {
        for(int trun = 0 ; trun < arr.length-1 ; trun++) {
            for(int prev = 0 ; prev < arr.length -1 ; prev++) {
                if(arr[prev] < arr[prev+1]) {
                    int temp = arr[prev+1];
                    arr[prev+1] = arr[prev];
                    arr[prev] = temp;
                }
            }            
        }
    }

    public static void selectionSort(int arr[]) {
        for(int turn=0 ; turn<arr.length -1 ; turn++){
            int minPos = turn;
            for(int prev=turn+1 ; prev<arr.length ; prev++) {
                if(arr[prev] > arr[minPos]){
                    minPos = prev ;
                }
            }
            //swap
            int temp = arr[turn];
            arr[turn] = arr[minPos];
            arr[minPos] = temp; 
        }
    }

    public static void insertonSort(int arr[]) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int curr = arr[i];
            int prev = i-1;
            while (prev >= 0 && curr > arr[prev]) {
                
            }
        }
    }

    public static void countingSort(int arr[]) {
        int largest = Integer.MIN_VALUE;
        for(int i = 0 ; i < arr.length ; i++) {
            largest = Math.max(largest, arr[i]);
        }

        int count[] = new int[largest+1];
        for(int i = 0 ; i < arr.length ; i++) {
            count[arr[i]]++;
        }

        //sorting
        int j = 0 ;
        for(int i = 0 ; i < count.length ; i++) {
            while(count[i] > 0){
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {3,6,2,1,8,7,4,5,3,1};
        countingSort(arr);
        printArr(arr);
    }
}
