// 156_3W6_A ***************************
package project;

public final class DENTIST extends Employee {

  private String specialty;

    public DENTIST() { 
        this(0,"", "", "", "", 0, ' ', null, null);
    }
    
    public DENTIST(int jobID,String phoneNum, String specialty, String firstName, String lastName, int age, char gender, Appointment[] appointment, File file) {
        super(jobID,phoneNum, firstName, lastName, age, gender, appointment, file);

        this.specialty = specialty;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }
    
    @Override
   public void displayAppointment() {
        if (getAppointment() == null) {
            System.err.println("You don't have any appointments..");
        } else {
            for (Appointment app : getAppointment()) {
                System.out.println(app);
            }
        }
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Specialty: " + getSpecialty());
         System.out.println();
        System.out.println("--- Appointment information ---");
          try {
            for (Appointment app : getAppointment()) {
                System.out.println(app);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("You don't have any appointments..");
        }
        displayAppointment();
        System.out.println("Congratulations! you have 15% discount on your total price <3\n");
        System.out.println("--- File information ---");
        getFile();
        }
    }


