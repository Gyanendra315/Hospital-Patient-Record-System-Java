
    import java.util.ArrayList;
import java.util.Scanner;

// Patient Class
class Patient {

    int id;
    String name;
    int age;
    String disease;
    String doctor;
    String contact;

    // Constructor
    Patient(int id, String name, int age, String disease,
            String doctor, String contact) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.doctor = doctor;
        this.contact = contact;
    }

    // Display Function
    void displayPatient() {

        System.out.println("\n-----------------------------------");
        System.out.println("Patient ID      : " + id);
        System.out.println("Patient Name    : " + name);
        System.out.println("Age             : " + age);
        System.out.println("Disease         : " + disease);
        System.out.println("Doctor Assigned : " + doctor);
        System.out.println("Contact Number  : " + contact);
        System.out.println("-----------------------------------");
    }
}

// Main Class
public class HospitalPatientRecordSystem {

    static Scanner sc = new Scanner(System.in);

    // ArrayList for storing patients
    static ArrayList<Patient> patientList = new ArrayList<>();

    // Add Patient Function
    static void addPatient() {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String doctor = sc.nextLine();

        System.out.print("Enter Contact Number: ");
        String contact = sc.nextLine();

        Patient p = new Patient(id, name, age, disease, doctor, contact);

        patientList.add(p);

        System.out.println("\nPatient Record Added Successfully!");
    }

    // View All Patients Function
    static void viewPatients() {

        if (patientList.isEmpty()) {

            System.out.println("\nNo Patient Records Found!");
            return;
        }

        System.out.println("\n===== ALL PATIENT RECORDS =====");

        for (Patient p : patientList) {

            p.displayPatient();
        }
    }

    // Search Patient Function
    static void searchPatient() {

        System.out.print("Enter Patient ID to Search: ");
        int searchId = sc.nextInt();

        boolean found = false;

        for (Patient p : patientList) {

            if (p.id == searchId) {

                System.out.println("\nPatient Found!");
                p.displayPatient();

                found = true;
                break;
            }
        }

        if (!found) {

            System.out.println("\nPatient Record Not Found!");
        }
    }

    // Update Patient Function
    static void updatePatient() {

        System.out.print("Enter Patient ID to Update: ");
        int updateId = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (Patient p : patientList) {

            if (p.id == updateId) {

                System.out.print("Enter New Disease: ");
                p.disease = sc.nextLine();

                System.out.print("Enter New Doctor Name: ");
                p.doctor = sc.nextLine();

                System.out.print("Enter New Contact Number: ");
                p.contact = sc.nextLine();

                System.out.println("\nPatient Record Updated Successfully!");

                found = true;
                break;
            }
        }

        if (!found) {

            System.out.println("\nPatient Record Not Found!");
        }
    }

    // Delete Patient Function
    static void deletePatient() {

        System.out.print("Enter Patient ID to Delete: ");
        int deleteId = sc.nextInt();

        boolean found = false;

        for (Patient p : patientList) {

            if (p.id == deleteId) {

                patientList.remove(p);

                System.out.println("\nPatient Record Deleted Successfully!");

                found = true;
                break;
            }
        }

        if (!found) {

            System.out.println("\nPatient Record Not Found!");
        }
    }

    // Main Function
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println(" HOSPITAL PATIENT RECORD SYSTEM ");
            System.out.println("======================================");

            System.out.println("1. Add Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Patient");
            System.out.println("5. Delete Patient");
            System.out.println("6. Exit");

            System.out.print("\nEnter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addPatient();
                    break;

                case 2:
                    viewPatients();
                    break;

                case 3:
                    searchPatient();
                    break;

                case 4:
                    updatePatient();
                    break;

                case 5:
                    deletePatient();
                    break;

                case 6:
                    System.out.println("\nThank You For Using Hospital Patient Record System!");
                    break;

                default:
                    System.out.println("\nInvalid Choice! Please Try Again.");
            }

        } while (choice != 6);
    }
}

