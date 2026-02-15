// 156_3W6_A ***************************
package project;

import java.util.Scanner;
import java.util.ArrayList;
import java.lang.ArrayIndexOutOfBoundsException;
import java.lang.*;
import java.util.InputMismatchException;

public class Main {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        ArrayList<Person> personList = new ArrayList<>();
        ArrayList<File> FileList = new ArrayList<>();
        Person patient = new PATIENT();
        Person dentist = new DENTIST();
        Person staff = new CLINICSTAFF();
        Person p;
        Invoice invoice = new Invoice();
        Appointment appointment = new Appointment();
        int jobId = 0, natId = 0, randomFileNum = 0, age = 0, docCh = 0;
        String phoneNum = "", empPos = "", docSpe = "", birthDate = "", firstName = "", lastName = "", doctorName = "";
        char gender = ' ';
        System.out.println("\n******** Welcome to the Dentist Appointment Booking System ********\n");
        int choice = 0;
        do {
                char isDentist = ' ', answer = ' ';
                double thePrice = 0.0, newPrice = 0.0;
                boolean isWorking = false;
                System.out.println("choose option:");
                menu();
                while (true) {
                try { //try.......catch
                    System.out.print("\\\\ ");
                    choice = input.nextInt();
                    break;
                } catch (InputMismatchException e) {
                    System.err.println("Input must be an integer!");
                    input.next();
                }// end try.......catch
            }// end loop
                 System.out.println();

                switch (choice) {
//----------------------case 1--------------------------------------                    
                    case 1:// Book an appiontment
                        int ch = 0;
                    System.out.println("Choose your Service: ");
                    servicesMenu();
                    while (true) {
                        try {
                            System.out.print("\\\\ ");
                            ch = input.nextInt();
                            break;
                        } catch (InputMismatchException e) {
                            System.err.println("Input must be an integer!");
                            input.next();
                        }
                    }
                    //Check validation
                    if (ch < 1 || ch > 3) {
                        System.out.println("Sorry, there is no Service with this number!"
                                + "\nPlease enter the number of the service from above^");
                        System.out.print("\\\\ ");
                        ch = input.nextInt();
                    }
                    String service = appointment.serviceType(ch);
                    invoice.printPrice(ch);
                    thePrice = invoice.thePrice(ch);
                    System.out.print("\nAre you an employee in this clinice? \n    Y for Yes - N for NO: ");
                    answer = input.next().toUpperCase().charAt(0);
                    if (answer != 'Y' && answer != 'N') {
                        System.out.println("Invalid Answer!");
                        System.out.print("Are you employee in this clinic? \n    Y for Yes - N for NO: ");
                        answer = input.next().toUpperCase().charAt(0);
                    }
                    if (answer == 'Y') {
                        isWorking = true;
                        newPrice = invoice.disPrice(thePrice, isWorking);
                        System.out.print("Enter your job ID: ");
                        while (true) {
                            try { // Try .. Catch
                                jobId = input.nextInt();
                                break;
                            } catch (InputMismatchException e) {
                                System.out.print("Please enter your job ID correctly: ");
                                System.out.print("\\\\");
                                jobId = input.nextInt();
                            }
                        } // end trty catch
                        System.out.println("Are you a Dentist in this clinic?\n    Y for Yes - N for NO: ");
                        isDentist = input.next().toUpperCase().charAt(0);
                        // Cheks if this employee is a dentist or not
                        if (isDentist == 'Y') {
                            System.out.print("Enter your specialty: ");
                            docSpe = input.next();
                        } else if (isDentist == 'N') {
                            System.out.print("Enter your position: ");
                            empPos = input.next();
                        }
                    } // patient regestration
                    else if (answer == 'N') {
                        newPrice = invoice.disPrice(thePrice, isWorking);
                        System.out.print("Enter your national ID: ");
                        while (true) {
                            try {
                                natId = input.nextInt();
                                break;
                            } catch (InputMismatchException e) {
                                System.err.print("Please enter intger: ");
                                input.next();
                            }
                        }// end Try .. Catch
                        patient = null;
                    }

                    // Check if this dentist has a file or not
                    if (isDentist == 'Y') {
                        dentist = null;
                        for (Person employee : personList) {
                            if (employee instanceof DENTIST) {
                                int dentistID = (((DENTIST) employee).getJOB_ID());
                                if (dentistID == jobId) { // then this dentist has a file
                                    dentist = employee;
                                    break;
                                }
                            }
                        } // End loop
                    }

                    // Check if this staff has a file or not
                    if (isDentist == 'N') {
                        staff = null;
                        for (Person employee : personList) {
                            if (employee instanceof CLINICSTAFF) {
                                int staffID = ((CLINICSTAFF) employee).getJOB_ID();
                                if (staffID == jobId) { // then this Staff has a file
                                    staff = employee;
                                    break;
                                }
                            }
                        } // End loop
                    }

                    // Chacking if there is a patient regestired with this ID 
                    if (answer == 'N') {
                        patient = null;
                        for (Person person : personList) {
                            if (person instanceof PATIENT) {
                                int patientID = ((PATIENT) person).getNATIONAL_ID();
                                if (patientID == natId) { // Patient found
                                    patient = person;
                                    break;
                                }
                            }
                        }
                    }

                    // The patient is not found, so it will register as a new patient
                    if (patient == null || staff == null || dentist == null) {
                        System.out.println("\n--- Fill your information to open a new file ---");
                        System.out.println("Enter your phone number: ex. 05xxxxxxxx");
                        phoneNum = input.next();
                        System.out.print("Enter your First name: ");
                        firstName = input.next();
                        System.out.print("Enter your Last name: ");
                        lastName = input.next();
                        System.out.print("Enter your age: "); // try catch
                        while (true) {
                            try {
                                age = input.nextInt();
                                break;
                            } catch (InputMismatchException e) {
                                System.err.println("Please enter an intger: ");
                                input.next();
                            }
                        }
                        System.out.print("Enter your birthday date (day/month/year): "); // For File info
                        birthDate = input.next();
                        System.out.print("Enter your gender (M/F): ");
                        gender = input.next().toUpperCase().charAt(0);
                        if (gender != 'M' && gender != 'F') {
                            System.out.println("Sorry, Invallid gender value!"
                                    + "\nPlease enter 'M' for Male and 'F' for Female");
                            gender = input.next().toUpperCase().charAt(0);
                        }
                        System.out.println("File has been created sucsessfully!");
                        randomFileNum = (int) (9999 * Math.random()) + 100;
                        System.out.println("your file number is: " + randomFileNum);
                        System.out.println();
                    }
                    // Making the Appointment
                    System.out.println("\nEnter the date for the appointment:");
                    int month = 0,
                     day = 0;
                    while (true) {
                        try {
                            System.out.print("month: ");
                            month = input.nextInt();
                            System.out.print("day: ");
                            day = input.nextInt();
                            break;
                        } catch (InputMismatchException e) {
                            System.err.println("Invalid input! ");
                            input.next();
                        }
                    }
                    DATE date = new DATE(day, month);
                    System.out.println(date);
                    System.out.println("\nWhen do you want the appointment?"
                            + "\n\" ---We work from 9:00 AM to 22:00 PM---\"");
                    int hour = 0,
                     minute = 0;
                    while (true) {
                        try {
                            System.out.print("The hour by 24 system:\t");
                            hour = input.nextInt();
                            System.out.print("Minute:\t");
                            minute = input.nextInt();
                            break;
                        } catch (InputMismatchException e) {
                            System.err.println("Invalid input! ");
                            input.next();
                        }
                    }
                    TIME time = new TIME(hour, minute);
                    System.out.println(time);
                    System.out.println("\n--- Choose a doctor number from this list ---");
                    appointment.displayDoctors();
                    while (true) {
                        try {              // Try..Catch
                            System.out.print("\\\\ ");
                            docCh = input.nextInt();
                            doctorName = appointment.doctorChoice(docCh);
                            break;
                        } catch (ArrayIndexOutOfBoundsException e) {
                            System.err.println("Please enter a doctor number from the list");
                        } //end try.....catch
                    }// end loop

                    System.out.print("\nDo you want to confirm this appointment?\n   Y to confirm or N to cancle: ");
                    char yesNo = input.next().toUpperCase().charAt(0);
                    String status = status(yesNo);
                    System.out.println();
                    invoice = new Invoice(newPrice, isWorking);
                    patient = new PATIENT(natId, phoneNum, firstName, lastName, age, gender, null, null);
                    staff = new CLINICSTAFF(jobId, phoneNum, empPos, firstName, lastName, age, gender, null, null);
                    dentist = new DENTIST(jobId, phoneNum, docSpe, firstName, lastName, age, gender, null, null);
                    appointment = new Appointment(doctorName, status, date, time, service, invoice);

                    // Creating new files
                    File file = new File(randomFileNum, birthDate);

                    FileList.add(file);//add the file to arraylist write file

                    if (answer == 'N') {           // ---- Filling PATIENT information ----
                        // PATIENT Appointment List
                        Appointment[] patientAppointment = ((PATIENT) patient).getAppointment();
                        if (patientAppointment == null) {
                            patientAppointment = new Appointment[1];
                            patientAppointment[0] = appointment;
                            patient.setAppointment(patientAppointment);
                        } else {
                            Appointment[] appointment2 = new Appointment[patientAppointment.length + 1];
                            int counter = 0;
                            for (counter = 0; counter < appointment2.length; counter++) {
                                appointment2[counter] = patientAppointment[counter];
                            }
                            appointment2[counter] = appointment; // Last index
                            patient.setAppointment(appointment2);
                        }
                        patientAppointment = ((PATIENT) patient).getAppointment();
                        patient = new PATIENT(natId, phoneNum, firstName, lastName, age, gender, patientAppointment, file);
                        personList.add(patient);
                        patient.display();
                    } else if (answer == 'Y') {
                        if (isDentist == 'Y') { // ----- Filling DENTIST information -----
                            // DENTIST Appointment List
                            Appointment[] dentistAppointment = ((DENTIST) dentist).getAppointment();
                            if (dentistAppointment == null) {
                                dentistAppointment = new Appointment[1];
                                dentistAppointment[0] = appointment;
                                dentist.setAppointment(dentistAppointment);
                            } else {
                                Appointment[] appointment2 = new Appointment[dentistAppointment.length + 1];
                                int counter = 0;
                                for (counter = 0; counter < appointment2.length; counter++) {
                                    appointment2[counter] = dentistAppointment[counter];
                                }
                                appointment2[counter] = appointment; // Last index
                                dentist.setAppointment(appointment2);
                            }
                            dentist = new DENTIST(jobId, phoneNum, docSpe, firstName, lastName, age, gender, dentistAppointment, file);
                            personList.add(dentist);
                            dentist.display();
                        } else if (isDentist == 'N') { // ----- Filling STAFF information -----
                            // STAFF Appointment List
                            Appointment[] staffAppointment = ((CLINICSTAFF) staff).getAppointment();
                            if (staffAppointment == null) {
                                staffAppointment = new Appointment[1];
                                staffAppointment[0] = appointment;
                                staff.setAppointment(staffAppointment);
                            } else {
                                Appointment[] appointment2 = new Appointment[staffAppointment.length + 1];
                                int counter = 0;
                                for (counter = 0; counter < appointment2.length; counter++) {
                                    appointment2[counter] = staffAppointment[counter];
                                }
                                appointment2[counter] = appointment; // Last index
                                staff.setAppointment(appointment2);
                            }
                            staff = new CLINICSTAFF(jobId, phoneNum, empPos, firstName, lastName, age, gender, staffAppointment, file);
                            personList.add(staff);
                            staff.display();
                        }
                    }

                    //---------------------write file----------------------
                    WriteFiles write = new WriteFiles();
                    write.openTextFile("stored files.txt");
                    for (File ele : FileList) {
                        write.writeToFile(ele);
                    }
                    write.closeFile();
                    //--------------------End of write file----------------
                    break;

 //----------------------case 2--------------------------------------   
                    case 2: //  Cancel all appointments.
                          System.out.print("\nAre you an employee in this clinice? \n    Y for Yes - N for NO: ");
                    answer = input.next().toUpperCase().charAt(0);
                    // Check Validation
                    if (answer != 'Y' && answer != 'N') {
                        System.out.println("Invalid Answer!");
                        System.out.print("Are you employee in this clinic? \n    Y for Yes - N for NO: ");
                        answer = input.next().toUpperCase().charAt(0);
                        // search for patient appointments
                    } else if (answer == 'N') {
                        System.out.print("Enter your Natoinal ID: ");
                        int natID = input.nextInt();
                        patient = null;
                        for (Person person : personList) {
                            if (person instanceof PATIENT) {
                                int patientID = ((PATIENT) person).getNATIONAL_ID();
                                if (patientID == natID) { // Patient found
                                    patient = person;
                                    break;
                                }
                            }
                        } // end loop
                        if (patient != null) {
                            patient.setAppointment(null);
                                System.out.println("\n-- All your Appointments have been Cancelled successfully --\n");
                        } else {
                            System.out.println("\n-- You did not book an appointment --\n");
                        }
                    } else if (answer == 'Y') { // Chack for the dentist and the staff
                        while (true) {
                            try {
                                System.out.print("Enter your job ID: ");
                                jobId = input.nextInt();
                                break;
                            } catch (NumberFormatException e) {
                                System.err.print("Invalid Input!");
                                input.next();
                            }
                        }
                        // Cheks if this employee is a dentist or not
                        System.out.println("Are you a Dentist in this clinic?\n    Y for Yes - N for NO: ");
                        isDentist = input.next().toUpperCase().charAt(0);
                        if (isDentist == 'Y') { // it is a dentist
                            // display dentist appointments
                            dentist = null;
                            for (Person employee : personList) {
                                if (employee instanceof DENTIST) {
                                    int dentistID = (((DENTIST) employee).getJOB_ID());
                                    if (dentistID == jobId) { // dentist found
                                        dentist = employee;
                                        break;
                                    }
                                }
                            }// end loop
                            if (dentist != null) {
                                dentist.setAppointment(null);
                                    System.out.println("\n-- All your Appointments have been Cancelled successfully --\n");
                            } else {
                                System.out.println("\n-- You did not book an appointment --\n");
                            }
                        } else if (isDentist == 'N') { // it is a staff
                            // display staff appointments
                            staff = null;
                            for (Person employee : personList) {
                                if (employee instanceof CLINICSTAFF) {
                                    int staffID = ((CLINICSTAFF) employee).getJOB_ID();
                                    if (staffID == jobId) { // staff found
                                        staff = employee;
                                        break;
                                    }
                                }
                            } // end loop
                            if (staff != null) {
                                staff.setAppointment(null);
                                System.out.println("\n-- All your Appointments have been Cancelled successfully --\n");
                            } else {
                                System.out.println("\n-- You did not book an appointment --\n");
                            }
                        }
                    }
                    break;
                        
//----------------------case 3--------------------------------------   
                    case 3: // Show my apppointments.
                      System.out.print("\nAre you an employee in this clinice? \n    Y for Yes - N for NO: ");
                    answer = input.next().toUpperCase().charAt(0);
                    if (answer != 'Y' && answer != 'N') {
                        System.out.println("Invalid Answer!");
                        System.out.print("Are you employee in this clinic? \n    Y for Yes - N for NO: ");
                        answer = input.next().toUpperCase().charAt(0);

                        // display patient appointments
                    } else if (answer == 'N') {
                        int natID = 0;
                        System.out.print("Enter your Natoinal ID: ");
                        while (true) {
                            try { //try....catsh
                                natID = input.nextInt();
                                break;
                            } catch (InputMismatchException e) {
                                System.err.println("Input must be an integer!");
                                System.out.print("\\\\ ");
                                input.next();
                            }//end try....catsh
                        }// end loop
                        patient = null;
                        int i = 1;
                        System.out.println("\n--- Appointment information ---");
                        for (Person person : personList) {
                            if (person instanceof PATIENT) {
                                int patientID = ((PATIENT) person).getNATIONAL_ID();
                                if (patientID == natID) { // Patient found
                                    patient = person;
                                    System.out.println("* Appointment Number: " + i);
                                    patient.displayAppointment();
                                    System.out.println("------------");
                                    i++;
                                }
                            }
                        }
                    } else if (answer == 'Y') {
                        System.out.print("Enter your job ID: ");
                        while (true) {
                            try { // try.....catch
                                jobId = input.nextInt();
                                break;
                            } catch (InputMismatchException e) {
                                System.out.print("\\\\");
                                input.next();
                            } //end try.....catch
                        }// end loop
                        System.out.println("Are you a Dentist in this clinic?\n    Y for Yes - N for NO: ");
                        isDentist = input.next().toUpperCase().charAt(0);
                        // Cheks if this employee is a dentist or not
                        if (isDentist == 'Y') {
                            // display dentist appointments
                            dentist = null;
                            int i = 1;
                            System.out.println("\n--- Appointment information ---");
                            for (Person employee : personList) {
                                if (employee instanceof DENTIST) {
                                    int dentistID = (((DENTIST) employee).getJOB_ID());
                                    if (dentistID == jobId) { // dentist found
                                        dentist = employee;
                                        System.out.println("* Appointment Number: " + i);
                                        dentist.displayAppointment();
                                        System.out.println("------------");
                                        i++;
                                    }
                                }
                            }
                        } else if (isDentist == 'N') {
                            // display staff appointments
                            staff = null;
                            int i = 1;
                            System.out.println("\n--- Appointment information ---");
                            for (Person employee : personList) {
                                if (employee instanceof CLINICSTAFF) {
                                    int staffID = ((CLINICSTAFF) employee).getJOB_ID();
                                    if (staffID == jobId) { // staff found
                                        staff = employee;
                                        System.out.println("* Appointment Number: " + i);
                                        staff.displayAppointment();
                                        System.out.println("------------");
                                        i++;
                                    }
                                }
                            }
                        }
                    }

                    if (patient == null || dentist == null || staff == null) {
                        System.out.println("\n-- You did not book an appointment --\n");
                    }
                    break;
                        
//----------------------case 4--------------------------------------   
                    case 4: // Show Services.
                        GUI.main(null);
                        break;
                        
//----------------------case 5--------------------------------------   
                    case 5: //  Show Clinics' working hours.
                        System.out.println("--- Working Hours ---");
                        System.out.println("Saturday ~ Thurusday Open "
                                + "\n  9:00 AM - 22:00 PM");
                        System.out.println("We are closed on Friday\n");
                        break;
                        
//----------------------case 6--------------------------------------   
                    case 6: //  Show stored files
                        //Read files
                        ReadFiles read = new ReadFiles();
                        read.openTextFile("stored files.txt");
                        read.readFromFile();
                        read.closeFile();
                        //End read files
                        System.out.println("");
                        break;

//----------------------case 7--------------------------------------                           
                    case 7: // Contact us.
                        System.out.println("--- Find us on ---"
                                + "\nPhone number: 011344440895"
                                + "\nEmail: Dentist@javaProject.pnu.sa\n");
                        break;

 //----------------------case 8--------------------------------------                          
                    case 8: // Exit.
                        System.out.println("Thank you for visiting our Clinic <3");
                        break;

 //----------------------default--------------------------------------                          
                    default:
                        System.out.println("Invalid choice!!");
                        System.out.println("Please choose from the menu\n");
                }
        } while (choice != 8);

    }// end main

    public static void menu() {
        System.out.println("1- Book an appiontment."
                + "\n2- Cancel all appointments."
                + "\n3- Show my apppointments."
                + "\n4- Show Services."
                + "\n5- Show Clinics' working hours."
                + "\n6- Show stored files."
                + "\n7- Contact us."
                + "\n8- Exit.");

    }// End menu

    public static void servicesMenu() {
        System.out.println("--- Our Services ---"
                + "\n1-Tooth Removal"
                + "\n2-Filling"
                + "\n3-Braces");
    }// End services menu

    public static String servicesGUI() {
        return ("\n1-Tooth Removal \t   300 SAR\n"
                + "\n2-Filling \t\t   300 SAR\n"
                + "\n3-Braces \t\t   5500 SAR");
    }// End services GUI

    public static String status(char yN) {
        String status = "";
        if (yN != 'N' && yN != 'Y') {
            System.out.println("Invallid choice! Enter (Y) to confirm or (N) to cancel");
            yN = input.next().toUpperCase().charAt(0);
        }
        if (yN == 'Y') {
            status = "Confirmmed";
            System.out.println("Your appointment has been confirmed.");
        } else if (yN == 'N') {
            status = "Cancelled";
            System.out.println("Your appointment has been Cancelled.");
        }
        return status;
    }// End status
}// End claass
