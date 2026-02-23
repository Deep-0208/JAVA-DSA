import java.util.Scanner;

public class Operation_real_imaginary{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter real and imagnari part of first complex number");
        int r1 = sc.nextInt();
        int i1 = sc.nextInt();
        Complex c1 = new Complex(r1, i1);
        
        System.out.println("Enter real and imagnari part of second complex number");
        int r2 = sc.nextInt();
        int i2 = sc.nextInt();
        Complex c2 = new Complex(r2, i2);

        Complex sum = c1.add(c2);
        Complex subtract = c1.subtract(c2);
        Complex muliply = c1.multiply(c2);

        System.out.println("Sum: ");
        sum.print();

        System.out.println("Subtract: ");
        subtract.print();

        System.out.println("Multiplication: ");
        muliply.print();
        
    }
}

class Complex{
    int real , imag;

    Complex(int r , int i) {
        real = r;
        imag = i;
    }

    Complex add(Complex c2){
        return new Complex(this.real + c2.real , this.imag + c2.imag);
    }

    Complex subtract(Complex c2){
        return new Complex(this.real - c2.real , this.imag - c2.imag);
    }

    Complex multiply(Complex c2){
        int r = this.real * c2.real - this.imag * c2.imag;
        int i = this.real * c2.real + this.imag * c2.imag;
        return new Complex(r, i);
    }
    
    void print(){
        if(imag >= 0) {
            System.out.println(real + "+" + imag + "i");
        }else{
            System.out.println(real + "-" + (-imag) + "i");
        }
    }
}
