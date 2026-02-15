// Que 2. Define a class Time to represent Time (like 3 hr 45 min 20 sec). Declare appropriate
// number of instance member variables and also define instance member functions to
// set values for time and display values of time.


package oop;

class Time{
    int hr;
    int min;
    int sec;
     
    public void setTime(int hours, int minutes, int seconds){
        this.hr = hours;
        this.min = minutes;
        this.sec = seconds;
    }

    public void printTime(){
        System.out.println("Time "+ this.hr + "hr : "+ this.min + "min : " + this.sec +"sec");
    }
}

public class q2 {
    public static void main(String[] args){
        Time t1 = new Time();
        t1.setTime(12, 45, 55);
        t1.printTime();
    }
}
