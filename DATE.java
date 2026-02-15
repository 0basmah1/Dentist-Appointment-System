// 156_3W6_A ***************************
package project;
import java.util.Scanner;
public final class DATE {
    Scanner input=new Scanner(System.in);
    
    private int day;
     private int month;
      private final int YEAR=2023; 

    public DATE() {
        this(0,0);
    }

    public DATE(int day, int month) {
      setDay(day);
      setMonth(month);
     
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
         if(day<1 || day>31){
        System.out.println("\nEnter the correct day:");
         System.out.print("\\\\");
        this.day=input.nextInt();
    }else{
            this.day = day; 
         }
        
    }

    public int getMonth() {
        
        return month;
    }

    public void setMonth(int month) {
                if(month<1 || month>12){
            System.out.println("\nEnter the correct month:");
             System.out.print("\\\\");
             this.month=input.nextInt();
        }else{
                  this.month = month;  
                }
        
    }

    public int getYEAR() {
        return YEAR;
    }
  
         @Override
    public String toString(){
       return String.format("The date is (day/month/year): %02d/%02d/%04d", getDay(), getMonth(),getYEAR()); 
}
}
