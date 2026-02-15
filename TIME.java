// 156_3W6_A ***************************
package project;

import java.util.Scanner;

public final class TIME {

    Scanner input = new Scanner(System.in);

    private int hour;
    private int minute;

    public TIME() {
        this(0, 0);
    }

    public TIME(int hour, int minute) {
      setHour(hour);
       setMinute(minute);
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        if (hour < 9 || hour >= 22) {
            System.out.println("\nchoose correct hour:");
            System.out.print("\\\\");
            this.hour = input.nextInt();
        } else {
            this.hour = hour;
        }
    }

    public int getMinute() {
        return minute;
    }

    public void setMinute(int minute) {
        if (minute < 0 || minute > 59) {
            System.out.println("\nEnter the correct minute:");
            System.out.print("\\\\");
            this.minute = input.nextInt();
        } else {
            this.minute = minute;
        }

    }

    @Override
    public String toString() {
        return String.format("The time is: %02d:%02d", getHour(), getMinute());
    }
}
