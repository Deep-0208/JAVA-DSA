public class BasicOperations {
    public static void oddOrEven(int n) {
        int bitMask = 1;
        if((n & bitMask) == 0) {
            System.out.println("Number is even");
        }
        else{
            System.out.println("Number is odd");
        }
    }

    public static int getI(int n , int i){
        int bitMask = 1 << i;
        if((n & bitMask) == 0){
            return 0;
        }else{
            return 1;
        }
    }

    public static int setI(int n , int i) {
        int bitMask = 1<<i ;
        return n | bitMask ;
    }

    public static int clearI(int n , int i) {
        int bitMask = ~(1<<i) ;
        return n & bitMask ;
    }

    public static int updateI(int n , int i , int newBit) {
        if(newBit == 0){
            return clearI(n, i);
        }else{
            return setI(n, i);
        }

        //2nd Approch
        /*
        n = clearI(n, i);
        int bitMask = newBit<<i;
        return n | bitMask;
        */   
    }

    public static int clearIBits(int n , int i) {
        int bitMask = (~0)<<i;
        return n & bitMask;
    }

    public static int clearBitsinRange(int n , int i ,int j) {
        int a = (~0)<<i;
        int b = (1<<i)-1;
        int bitMask = a | b;
        return n & bitMask;
    }


    public static void main(String args[]){
        
        System.out.println(clearIBits(15 , 2));
    }
}
