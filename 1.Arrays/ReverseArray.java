public class ReverseArray {

    public static void ReverseArray(int number[]){
        int first=0 , last=number.length - 1 ;

        while(first < last){
            int temp = number[last];
            number[last] = number[first];
            number[first] = temp;

            first++;
            last--;

        } 
    }
    public static void main(String[] args) {
        int numbers[] = {2 , 4 , 6 , 8};
        
        System.out.println("Numbers before reverse");
        for(int i=0 ; i<numbers.length ; i++){
            System.out.print(numbers[i] + " ");
        }
        ReverseArray(numbers);
        System.out.println("Numbers after reverse");
        for(int i=0 ; i<numbers.length ; i++){
            System.out.print(numbers[i] + " ");
        }
        
    }
}
