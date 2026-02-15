// 156_3W6_A ***************************
package project;

public abstract class Person {

    private String firstName;
    private String lastName;
    private int age;
    private char gender;
    private String phoneNum;
    private Appointment[] appointment;
    private File file;

    public Person() {
        this("", "", "", 0, ' ', null, null);
    }

    public Person(String phoneNum, String firstName, String lastName, int age, char gender, Appointment[] appointment, File file) {
        this.phoneNum = phoneNum;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        setAppointment(appointment);
        setFile(file);
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public Appointment[] getAppointment() {
        return appointment;
    }

    public void setAppointment(Appointment[] appointment) {
        this.appointment = appointment;
    }

    public File getFile() {
        return file;
    }

    public void setFile(File file) {
        this.file = file;
    }
    
    
    public abstract void displayAppointment();

    public void display() {
        System.out.println("___________________________________");
        System.out.println("First Name: " + getFirstName());
        System.out.println("Last Name: " + getLastName());
        System.out.println("Age: " + getAge());
        System.out.println("Gender: " + getGender());
        System.out.println("Phone Nunber: " + getPhoneNum());
    }
}
