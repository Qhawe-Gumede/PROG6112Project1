import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);
    static HospitalSystem hospital = new HospitalSystem();
    private static Patient Patient;

    public static void main(String[] args) {

        int choice;

        do {

            displayMenu();

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    registerPatient();
                    break;

                case 2:
                    searchPatient();
                    break;

                case 3:
                    updatePatient();
                    break;

                case 4:
                    deletePatient();
                    break;

                case 5:
                    hospital.displayAllPatients();
                    break;

                case 6:
                    allocateBed();
                    break;

                case 7:
                    releaseBed();
                    break;

                case 8:
                    hospital.displayWardLayout();
                    break;

                case 9:
                    hospital.displayAvailableBeds();
                    break;

                case 10:
                    hospital.displayOccupiedBeds();
                    break;

                case 11:
                    hospital.displayReports();
                    break;

                case 12:
                    hospital.sortBySurname();
                    System.out.println("Patients sorted by surname.");
                    break;

                case 13:
                    hospital.sortByPatientID();
                    System.out.println("Patients sorted by Patient ID.");
                    break;

                case 0:
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    public static void displayMenu() {

        System.out.println(" MEDICARE HOSPITAL ADMISSION SYSTEM");

        System.out.println("1. Register Patient");
        System.out.println("2. Search Patient");
        System.out.println("3. Update Patient");
        System.out.println("4. Delete Patient");
        System.out.println("5. Display All Patients");

        System.out.println("\n--- BED MANAGEMENT ---");

        System.out.println("6. Allocate Bed");
        System.out.println("7. Release Bed");
        System.out.println("8. Display Ward Layout");
        System.out.println("9. Display Available Beds");
        System.out.println("10. Display Occupied Beds");

        System.out.println("\n--- REPORTS ---");

        System.out.println("11. Display Reports");

        System.out.println("\n--- SORTING ---");

        System.out.println("12. Sort by Surname");
        System.out.println("13. Sort by Patient ID");

        System.out.println("\n0. Exit");
        System.out.println("======================================");
    }

    public static void registerPatient() {

        System.out.println("\n===== REGISTER PATIENT =====");

        System.out.print("Patient ID: ");
        String id = input.nextLine();

        if (hospital.searchPatient(id) != null) {
            System.out.println("Patient ID already exists.");
            return;
        }

        System.out.print("First Name: ");
        String firstName = input.nextLine();

        System.out.print("Last Name: ");
        String lastName = input.nextLine();

        System.out.print("Age: ");
        int age = input.nextInt();
        input.nextLine();

        System.out.print("Gender: ");
        String gender = input.nextLine();

        System.out.print("Medical Condition: ");
        String condition = input.nextLine();

        System.out.println("Patient Category:");
        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");

        System.out.print("Choose category: ");
        int categoryChoice = input.nextInt();
        input.nextLine();

        PatientCategory category;

        switch (categoryChoice) {
            case 1:
                category = PatientCategory.INPATIENT;
                break;

            case 2:
                category = PatientCategory.OUTPATIENT;
                break;

            case 3:
                category = PatientCategory.EMERGENCY;
                break;

            default:
                System.out.println("Invalid category.");
                return;
        }

        Patient patient = null;

        if (category == PatientCategory.INPATIENT) {
            Patient = new Patient(
                id,
                firstName,
                lastName,
                age,
                gender,
                condition,
                category,
                "Ward 1",
                "Not Allocated"
            );
        } else {
            patient = new Patient(
                id,
                firstName,
                lastName,
                age,
                gender,
                condition,
                category
            );
        }

        if (hospital.registerPatient(patient)) {
            System.out.println("Patient registered successfully.");
        } else {
            System.out.println("Patient registration failed.");
        }
    }

    public static void searchPatient() {

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        Patient patient = hospital.searchPatient(id);

        if (patient != null) {
            patient.displayDetails();
        } else {
            System.out.println("Patient not found.");
        }
    }

    public static void updatePatient() {

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        Patient patient = hospital.searchPatient(id);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.print("New First Name: ");
        String firstName = input.nextLine();

        System.out.print("New Last Name: ");
        String lastName = input.nextLine();

        System.out.print("New Age: ");
        int age = input.nextInt();
        input.nextLine();

        System.out.print("New Gender: ");
        String gender = input.nextLine();

        System.out.print("New Medical Condition: ");
        String condition = input.nextLine();

        hospital.updatePatient(
            id,
            firstName,
            lastName,
            age,
            gender,
            condition
        );

        System.out.println("Patient details updated.");
    }

    public static void deletePatient() {

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        if (hospital.deletePatient(id)) {
            System.out.println("Patient deleted successfully.");
        } else {
            System.out.println("Patient not found.");
        }
    }

    public static void allocateBed() {

        System.out.print("Enter Inpatient ID: ");
        String patientID = input.nextLine();

        System.out.print("Enter Bed Number (B01-B20): ");
        String bedNumber = input.nextLine();

        if (hospital.allocateBed(patientID, bedNumber)) {
            System.out.println("Bed allocated successfully.");
        } else {
            System.out.println(
                "Bed allocation failed. Check that the patient is an "
                + "inpatient and the bed is available."
            );
        }
    }

    public static void releaseBed() {

        System.out.print("Enter Patient ID: ");
        String patientID = input.nextLine();

        if (hospital.releaseBed(patientID)) {
            System.out.println("Bed released successfully.");
        } else {
            System.out.println("Patient does not have an allocated bed.");
        }
    }
}