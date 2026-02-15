// 156_3W6_A ***************************
package project;

public final class CLINICSTAFF extends Employee {

    private String jobInClinic;

    public CLINICSTAFF() {
        this(0, "", "", "", "", 0, ' ', null, null);
    }

    public CLINICSTAFF(int jobID, String phoneNum, String jobInClinic, String firstName, String lastName, int age, char gender, Appointment[] appointment, File file) {
        super(jobID, phoneNum, firstName, lastName, age, gender, appointment, file);
        this.jobInClinic = jobInClinic;

    }

    public String getJobInClinic() {
        return jobInClinic;
    }

    public void setJobInClinic(String jobInClinic) {
        this.jobInClinic = jobInClinic;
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
        System.out.println("Your job in the dentist clinic: " + getJobInClinic());
        System.out.println();
        System.out.println("--- Appointment information ---");
        displayAppointment();
        System.out.println("Congratulations! you have 15% discount on your total price <3\n");
        System.out.println("--- File information --- ");
        getFile();

    }

}
