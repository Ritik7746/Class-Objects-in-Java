// Que 1. Define a class Complex to represent a complex number. Declare instance member
// variables to store real and imaginary part of a complex number, also define instance
// member functions to set values of complex number and print values of complex
// number


package oop;

class Complex{
    int imaginary;
    int real;

    public void set(int x, int y){
        imaginary = x;
        real = y;
    }
    public void printData(){
        System.out.println(this.real + " + " + this.imaginary +"i");
    }
}


public class q1 {
    public static void main(String[] args){
        Complex num1 = new Complex();
        Complex num2 = new Complex();
        num1.set(3,4);
        num2.set(2,3);
        num1.printData();
        num2.printData();
    }
}
