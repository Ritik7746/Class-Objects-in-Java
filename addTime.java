// 2. Define a class Time to represent a time with instance variables h,m and s to store hour, minute and second. Also define following member functions
// a. void setTime(int,int,int)
// b. void showTime()
// c. void normalize()
// d. Time add(Time)


package oop;

class Time{
    int h, m, s;
    public void setTime(int hr, int min, int sec){
        this.h = hr;
        this.m = min;
        this.s = sec;
    }

    public void showTime(){
        System.out.println(h+"hr : " + m + "min : "+ s + "sec");
    }

    public void normalize(){
        m = m + (s/60); // normaliz seconds
        s = s % 60;

        h = h + (m/60); // normalized minutes
        m = m % 60;
    }

    public Time add(Time t){
        Time temp = new Time();
        temp.h = this.h + t.h;  // "this"keyword reffer to the t1(jis object ne is function ko call kiya) and t is t2(that is passed in add())
        temp.m = this.m + t.m;
        temp.s = this.s + t.s;
        
        temp.normalize();
        return temp;
    }
}

public class addTime {
    public static void main(String[] args){
        Time t1 = new Time();
        Time t2 = new Time();
        Time t3 = new Time();

        t1.setTime(15, 70, 24);
        t2.setTime(1, 30, 70);

        t3 = t1.add(t2);
        System.out.print("Calculated time : ");
        t3.showTime();
    }
    
}
