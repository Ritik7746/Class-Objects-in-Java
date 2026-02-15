// Que 4.Define a class Greatest and define instance member function to find Largest among
// 3 numbers using classes.


package oop;

import java.util.Scanner;

class Greatest{
    int num1;
    int num2;
    int num3;


    public void setData(int a, int b, int c){
        this.num1 = a;
        this.num2 = b;
        this. num3 = c;
    }

    public int greatest(){
        // int max = Math.max(Math.max(num1,num2), num3);
        // return max;
        if (num1 >= num2 && num1 >= num3) {
            return num1;
        } else if (num2 >= num1 && num2 >= num3) {
            return num2;
        } else {
            return num3;
        }
    }
}

public class q4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Greatest number = new Greatest();
        System.out.println("Enter 3 numberas : ");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();
        number.setData(n1, n2, n3);
        System.out.println("Largest number among "+ n1 + ", "+ n2 + ", "+ n3 + " is "+ number.greatest());
    }
}
