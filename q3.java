// Que 3. Define a class Factorial and define an instance member function to find the Factorial
// of a number using class.


package oop;

class Factorial{
    int num;

    public void setValue(int num){
        this. num = num;
    }
    public int calculateFact(){
        int fact = 1;
        if(num == 0 || num == 1){
            System.out.println("Factorial of "+num+" is "+1);
            return 0;
        }
        if(num < 0){
            System.out.println("Invalid number. Please enter valid number for calculate Factorial");
            return 0;
        }
        for(int i = 2; i <= num; i++){
            fact = fact*i;
        }return fact;
    }
}

public class q3 {
    public static void main(String[] args){
        Factorial num1 = new Factorial();
        num1.setValue(5);
        int ans = num1.calculateFact();
        if(ans != 0){
            System.out.println("Factorial is "+ans);
        }
    }
}
