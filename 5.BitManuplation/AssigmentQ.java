public class AssigmentQ {
    public static void swaping(int a , int b) {
        System.out.println("Before Swaping a is " + a + " and b is " + b );
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("After Swaping a is " + a + " and b is " + b );
    }

    public static int add(int num) {
        return -(~num);
    }
    public static void main(String[] args) {
        swaping(1, 2);
        System.out.println(add(1));;
    }
}
