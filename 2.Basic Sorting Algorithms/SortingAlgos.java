public class SortingAlgos {

    // 🔹 Utility function to print array
    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // 🔹 1️⃣ Bubble Sort
    // Idea: Repeatedly swap adjacent elements if they are in the wrong order.
    // Largest element "bubbles up" to the end in each pass.
    public static void BubbleSort(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) { // n-1 passes
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap arr[j] and arr[j + 1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.print("Sorted array (Bubble Sort): ");
        printArr(arr);
    }

    //optimized buubleSort
    public static void ModifideBubbleSort(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) { // n-1 passes
            boolean isSwaped = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap arr[j] and arr[j + 1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    isSwaped = true;
                }
            }
            if(isSwaped == false) break;
        }
        System.out.print("Sorted array (Bubble Sort): ");
        printArr(arr);
    }

    // 🔹 2️⃣ Selection Sort
    // Idea: Find the smallest element in the unsorted part and place it at the beginning.
    public static void SelectionSort(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i; // assume current element is minimum

            // find index of smallest element in unsorted part
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // swap current element with found minimum
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        System.out.print("Sorted array (Selection Sort): ");
        printArr(arr);
    }

    // 🔹 3️⃣ Insertion Sort
    // Idea: Take one element and insert it into its correct position in the sorted part.
    public static void InsertionSort(int arr[]) {
        for (int i = 1; i < arr.length; i++) {
            int curr = arr[i]; // current element
            int prev = i - 1;

            // Move all elements greater than curr one step ahead
            while (prev >= 0 && arr[prev] > curr) {
                arr[prev + 1] = arr[prev];
                prev--;
            }

            // place curr at its correct position
            arr[prev + 1] = curr;
        }

        System.out.print("Sorted array (Insertion Sort): ");
        printArr(arr);
    }

    // 🔹 4️⃣ Counting Sort
    // Idea: Count frequency of each element, then build sorted array.
    // Works only for non-negative integers.
    public static void CountingSort(int arr[]) {
        // find the largest element
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            largest = Math.max(largest, arr[i]);
        }

        // create count array
        int count[] = new int[largest + 1];

        // store frequency
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }

        // sort the array
        int j = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                arr[j] = i;
                j++;
                count[i]--;
            }
        }

        System.out.print("Sorted array (Counting Sort): ");
        printArr(arr);
    }

    public static void mergeSort(int arr[] , int si , int ei ) {
        if(si >= ei ) {
            return;
        }

        int mid = si + (ei - si)/2;
        mergeSort(arr, si, mid);
        mergeSort(arr, mid+1, ei);
        merge(arr, si, mid, ei);
    }

    public static void merge(int arr[] , int si, int mid, int ei) {
        int temp[] = new int[ei - si + 1];
        int i = si; //idx for 1st sorted arr
        int j = mid+1; //idx for 2nd sorted arr
        int k = 0; //idx for temp
        
        while (i <= mid && j <= ei) {
            if(arr[i] < arr[j]) {
                temp[k++] = arr[i++]; 
            }else{
                temp[k++] = arr[j++];
            }
        }

        //for leftover element of first sorted part
        while (i <= mid) {
            temp[k++] = arr[i++]; 
        }
        //for leftover element of second sorted part
        while (j <= ei) {
            temp[k++] = arr[j++]; 
        }
        
        //copy temp to original arr
        for(k=0 , i=si ; k<temp.length ; k++ , i++){
            arr[i] = temp[k];
        }
    }

    
    public static void quickSort(int arr[], int si , int ei) {
        if(si >= ei) return;

        int pidx = partation(arr, si, ei);
        quickSort(arr, si, pidx-1);
        quickSort(arr, pidx+1, ei);
    }
    
    public static int partation(int arr[] , int si , int ei){
        int pivot = arr[ei];
        int i = si -1; //to make space for smaller elements than pivot

        for(int j = si ; j<ei ; j++) {
            if(arr[j] <= pivot) {
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;

        return i;
    }

    // 🔹 Main Function
    public static void main(String[] args) {
        int arr1[] = {5, 4, 1, 3, 2};
        int arr2[] = {1, 4, 1, 3, 2, 4, 3, 7};
        int arr3[] = {6,3,9,2,5,8};

        // Uncomment one at a time to test
        // BubbleSort(arr1);
        // SelectionSort(arr1);
        // InsertionSort(arr1);
        // CountingSort(arr2);

        // mergeSort(arr3, 0, arr3.length-1);
        // System.out.print("Sorted array (Merge Sort): ");
        // printArr(arr3);

        quickSort(arr3, 0, arr3.length-1);
        printArr(arr3);
    }
}
