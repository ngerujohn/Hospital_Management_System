package HospialManagementSystem;
import java.util.Scanner;
public class main {
    static Scanner input = new Scanner(System.in);
    static final int MAX = 100;

    //Patient Class
    static class Patient{
        int id;
        String name;
        int age;
        String gender;
        String phone;

        Patient(int id, String name, int age, String gender, String phone){
            this.id = id;
            this.name = name;
            this.age = age;
            this.gender = gender;
            this.phone = phone;
        }
    }

    //Doctor Class
    static class Doctor{
        int id;
        String name;
        String specialization;

        Doctor(int id, String name, String specialization){
            this.id = id;
            this.name = name;
            this.specialization = specialization;

        }
    }

    //Appointment Class
    static class Appointment{
        int id;
        int patientId;
        int doctorId;
        String date;

        Appointment(int id, int patientId, int doctorId, String date){
            this.id = id;
            this.patientId = patientId;
            this.doctorId = doctorId;
            this.date = date;
        }
    }

    //Arrays to score records
    static Patient[] patients = new Patient[MAX];
    static Doctor[] doctors = new Doctor[MAX];
    static Appointment[] appointments = new Appointment[MAX];

    //Counters
    static int patientCount = 0;
    static int doctorCount = 0;
    static int appointmentCount = 0;

    public static void main(String[] args) {
        int choice;

        do{
            System.out.println("===============================");
            System.out.println(" JONTEZ HOSPITAL MANAGEMENT ");
            System.out.println("===============================");
            System.out.println("1. Register Patient");
            System.out.println("2. View all patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Register Doctor");
            System.out.println("5. View all doctors");
            System.out.println("6. Book Appointment");
            System.out.println("7. View all appointments");
            System.out.println("8. Exit");
            System.out.println("===============================");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    registerPatient();
                    break;

                case 2:
                    viewPatients();
                    break;

                case 3:
                    searchPatient();
                    break;

                case 4:
                    registerDoctor();
                    break;

                case 5:
                    viewDoctors();
                    break;

                case 6:
                    bookAppointment();
                    break;

                case 7:
                    viewAppointments();
                    break;

                case 8:
                    System.out.println("Thank you for using Jontez Hospital!");
                    break;
            
                default:
                    System.out.println("Invalid choice! Try again");
                    break;
            }
        } while (choice != 8) ;
        input.close();
            
        }

        //Method for reading integer input
        static int readInt(String message){
            while (true) {
                System.out.println(message);
                try {
                    return Integer.parseInt(input.nextLine());
                } catch(NumberFormatException e){
                    System.out.println("Please enter a valid number!");
                }
            }
        }

        //Register a patient
        static void registerPatient(){
            System.out.println("--- PATIENT REGISTRATION ---");
            if (patientCount == MAX) {
                System.out.println("Patient records are full");
                return;
            }
            int id = patientCount + 1;
            System.out.print("Enter Patient Name:");
            String name = input.nextLine();

            if (name.trim().isEmpty()) {
                System.out.println("Name cannot be empty");
                return;
            }


            int age = readInt("Enter age:");
            if (age <= 0 || age >= 120) {
                System.out.println("Please enter a valid age!");
                return;
            }

            System.out.print("Enter gender:");
            String gender = input.nextLine();

            System.out.println("Enter phone number:");
            String phone = input.nextLine();

            patients[patientCount] = new Patient(id, name, age, gender, phone);

            patientCount++;

            System.out.println("Patient registered successfully!");
            System.out.println("Patient ID: " + id);

        }

        //View Patients
        static void viewPatients(){
            System.out.println("--- REGISTERED PATIENTS ---");

            if (patientCount == 0) {
                System.out.println("No patients registered");
                return;
            }
            for(int i = 0; i < patientCount; i++){
                Patient p = patients[i];
                System.out.println("-----------------------");
                System.out.println("Patient ID:" + p.id);
                System.out.println("Name:" + p.name);
                System.out.println("Age:" + p.age);
                System.out.println("Gender:" + p.gender);
                System.out.println("Phone:" + p.phone);

            }
        }

        //Search for a patient
        static void searchPatient(){
            System.out.println("--- SEARCH PATIENT ---");
            int id = readInt("Enter patient ID:");
            boolean found = false;

            for( int i = 0; i < patientCount; i++){
                if (patients[i].id == id) {
                    Patient p = patients[i];
                    System.out.println("Patient found...");
                    System.out.println("ID:" + p.id);
                    System.out.println("Name:" + p.name);
                    System.out.println("Age:" + p.age);
                    System.out.println("Gender:" + p.gender);
                    System.out.println("Phone:" + p.phone);

                    found = true;
                    break;
                    
                }
            }
            if (!found) {
                System.out.println("Patient not found!");
            }
        }

        //Register Doctor
        static void registerDoctor(){
            System.out.println("--- DOCTOR REGISTRATION ---");
            if (doctorCount == MAX) {
                System.out.println("Doctor records are full!");
                return;
            }
            int id = doctorCount + 1;
            System.out.println("Enter doctor name:");
            String name = input.nextLine();
            if (name.trim().isEmpty()) {
                System.out.println("Doctor name cannot be empty");
                return;
            }

            System.out.println("Enter specialization:");
            String specialization = input.nextLine();
            if (specialization.trim().isEmpty()) {
                System.out.println("Specialization cannot be empty!");
                return;
            }
            doctors[doctorCount] = new Doctor(id, name, specialization);
            doctorCount++;
            System.out.println("Doctor registered successfully");
            System.out.println("Doctor ID" + id);
        }

        //View Doctors
        static void viewDoctors(){
            System.out.println("--- REGISTERED DOCTORS ---");
            if (doctorCount == 0) {
                System.out.println("No doctors registered!");
                return;
            } 
            for (int i = 0; i < doctorCount; i++){
                Doctor d = doctors[i];

                System.out.println("-------------------------");
                System.out.println("DoctorID:" + d.id);
                System.out.println("Name:" + d.name);
                System.out.println("Specialization:" + d.specialization);
            }
        }

        //Book an appointment
        static void bookAppointment(){
            System.out.println("--- BOOK APPOINTMENT ---");
            if (appointmentCount == MAX) {
                System.out.println("Appointment records are full");
                return ;
            }
            if (patientCount == 0 || doctorCount == 0) {
                System.out.println("Register at least one patient and one doctor first");
                return;
            }

            viewPatients();
            int patientId = readInt("Enter patient ID:");
            Patient selectedPatient = null;

            for (int i = 0; i < patientCount; i++){
                if (patients[i].id == patientId) {
                    selectedPatient = patients[i];
                    break;
                }
            }
            if (selectedPatient == null) {
                System.out.println("Patient not found:");
                return;
            }

            viewDoctors();
            int doctorId = readInt("Enter doctor ID:");
            Doctor selectedDoctor = null;

            for (int i = 0; i < patientCount; i++){
                if (doctors[i].id == doctorId) {
                    selectedDoctor = doctors[i];
                    break;
                }
            }
            if (selectedDoctor == null) {
                System.out.println("Doctor not found!");
                return;
            }
            System.out.println("Enter appointment date (DD/MM/YYYY):");
            String date = input.nextLine();

            if (date.trim().isEmpty()) {
                System.out.println("Date cannot be empty!");
                return;
            }
            int id = appointmentCount + 1;
            appointments[appointmentCount] = new Appointment(id, patientId, doctorId, date);

            appointmentCount++;

            System.out.println("Appointment booked successfully");
            System.out.println("Appointment ID:" + id);
            System.out.println("Patient:" + selectedPatient.name);
            System.out.println("Doctor:" + selectedDoctor.name);
            System.out.println("Date: " + date);

        }

        //View Appointments
        static void viewAppointments(){
            System.out.println("--- ALL APPOINTMENTS ---");
            if (appointmentCount == 0) {
                System.out.println("No appointments available");
                return;
            }

            for (int i = 0; i < appointmentCount; i++){
                Appointment a = appointments[i];
                Patient p = patients[a.patientId - 1];
                Doctor d = doctors[a.doctorId - 1];

                System.out.println("---------------------");
                System.out.println("Appointment ID:" + a.id);
                System.out.println("Patient:" + p.name);
                System.out.println("Doctor:" + d.name);
                System.out.println("Specialization:" + d.specialization);
                System.out.println("Date:" + a.date);
            }

        }
    }


