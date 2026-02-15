// 156_3W6_A ***************************
package project;

public class Appointment {
 private String doctorName;
    private String[] doctors;
    private String status; 
    private DATE date;
    private TIME time;
    private String services;
    private Invoice invoice;
    private static int count;

    public Appointment() {
        this(null, "", null, null, "", null);
    }

    public Appointment(String doctorName, String status, DATE date, TIME time, String services, Invoice invoice) {
        this.doctorName = doctorName;
          this.status = status;
        this.date = date;
        this.time = time;
        this.services = services;
         this.invoice = invoice;
        count++;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;

    }

    public String[] getDoctors() {
        return doctors;
    }

    public void setDoctors(String[] doctors) {
        this.doctors = doctors;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public DATE getDate() {
        return date;
    }

    public void setDate(DATE date) {
        this.date = date;
    }

    public TIME getTime() {
        return time;
    }

    public void setTime(TIME time) {
        this.time = time;
    }

    public String getServices() {
        return services;
    }

    public void setServices(String services) {
        this.services = services;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int count) {
        Appointment.count = count;
    }

    public void displayDoctors() {
        this.doctors = new String[4];
        doctors[0] = "Reem Ahmad ";
        doctors[1] = "Fahad Khalid ";
        doctors[2] = "Samar Sameer ";
        doctors[3] = "Abdullah Mohammad ";

        for (int i = 0; i < doctors.length; i++) {
            System.out.println((i + 1) + "- " + doctors[i]);
        }

    }

    public String doctorChoice(int choice) {
        return doctors[choice - 1];
    }

    public String serviceType(int serviceNum) {
        String serviceType = "";
        if (serviceNum == 1) {
            serviceType = "Tooth Removal";
        } else if (serviceNum == 2) {
            serviceType = "Filling";
        } else if (serviceNum == 3) {
            serviceType = "Braces";
        } else {
            System.out.println("Invalid choice");
        }
        return serviceType;
    }

    @Override
      public String toString() {
        return String.format("Your Service: %s\n"
                + "%s\n"
                + "Doctor Name: %s\n"
                + "Appointment Date: %S\n"
                + "Appointment Time: %S\n"
                + "Appointment Status: %s"
                , getServices(),invoice, getDoctorName(), getDate(), getTime(), getStatus());
    }

}
