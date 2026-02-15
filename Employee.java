// 156_3W6_A ***************************
package project;

public abstract class Employee extends Person {
    private final int JOB_ID;

      public Employee() {
    this(0,"", "","",0,' ',null,null);
    }

    public Employee(int JOB_ID, String phoneNum, String firstName, String lastName, int age, char gender, Appointment[] appointment, File file) {
        super(phoneNum,firstName, lastName, age, gender, appointment, file);
        this.JOB_ID = JOB_ID;
    }

    public int getJOB_ID() {
        return JOB_ID;
    }

    
    @Override
    public void display(){
         super.display();
        System.out.println("Job ID: "+ getJOB_ID());
       
        
    }
}

