// 156_3W6_A ***************************
package project;

public final class PATIENT extends Person {

    private final int NATIONAL_ID;

    public PATIENT() {
        this(0, "", "", "", 0, ' ', null, null);
    }

    public PATIENT(int NATIONAL_ID, String phoneNumber, String firstName, String lastName, int age, char gender, Appointment[] appointment, File file) {
        super(phoneNumber, firstName, lastName, age, gender, appointment, file);
        this.NATIONAL_ID = NATIONAL_ID;

    }

    public int getNATIONAL_ID() {
        return NATIONAL_ID;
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
        System.out.println("National ID: " + getNATIONAL_ID());
        System.out.println("\n--- Appointment information ---"); 
        displayAppointment();
        System.out.println("--- File information --- ");
        getFile(); 
        }
    }

