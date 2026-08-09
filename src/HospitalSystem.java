import java.util.ArrayList;
import java.util.Comparator;

public class HospitalSystem {

    private ArrayList<Patient> patients;
    private Bed[] beds;

    public HospitalSystem() {

        patients = new ArrayList<>();
        beds = new Bed[20];

        int bedNumber = 1;

        for (int i = 0; i < 20; i++) {
            beds[i] = new Bed("B" + String.format("%02d", bedNumber));
            bedNumber++;
        }
    }

  

    public boolean registerPatient(Patient patient) {

        if (searchPatient(patient.getPatientID()) != null) {
            return false;
        }

        patients.add(patient);
        return true;
    }

    public Patient searchPatient(String patientID) {

        for (Patient patient : patients) {

            if (patient.getPatientID().equalsIgnoreCase(patientID)) {
                return patient;
            }
        }

        return null;
    }

    public boolean updatePatient(String patientID,
                                 String firstName,
                                 String lastName,
                                 int age,
                                 String gender,
                                 String medicalCondition) {

        Patient patient = searchPatient(patientID);

        if (patient == null) {
            return false;
        }

        patient.setFirstName(firstName);
        patient.setLastName(lastName);
        patient.setAge(age);
        patient.setGender(gender);
        patient.setMedicalCondition(medicalCondition);

        return true;
    }

    public boolean deletePatient(String patientID) {

        Patient patient = searchPatient(patientID);

        if (patient == null) {
            return false;
        }

        releaseBed(patientID);
        patients.remove(patient);

        return true;
    }

    public void displayAllPatients() {

        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }

        for (Patient patient : patients) {
            patient.displayDetails();
        }
    }

   
    public boolean allocateBed(String patientID, String bedNumber) {

        Patient patient = searchPatient(patientID);

        if (patient == null) {
            return false;
        }

        if (patient.getCategory() != PatientCategory.INPATIENT) {
            return false;
        }

        Bed bed = findBed(bedNumber);

        if (bed == null || bed.isOccupied()) {
            return false;
        }

        // Check if patient already has a bed
        for (Bed b : beds) {

            if (b.isOccupied() &&
                b.getPatientID().equalsIgnoreCase(patientID)) {

                return false;
            }
        }

        bed.allocateBed(patientID);

        if (patient instanceof Inpatient) {

            Inpatient inpatient = (Inpatient) patient;
            inpatient.setBedNumber(bedNumber);
        }

        return true;
    }

    public boolean releaseBed(String patientID) {

        for (Bed bed : beds) {

            if (bed.isOccupied() &&
                bed.getPatientID().equalsIgnoreCase(patientID)) {

                bed.releaseBed();

                Patient patient = searchPatient(patientID);

                if (patient instanceof Inpatient) {
                    ((Inpatient) patient).setBedNumber("Not Allocated");
                }

                return true;
            }
        }

        return false;
    }

    private Bed findBed(String bedNumber) {

        for (Bed bed : beds) {

            if (bed.getBedNumber().equalsIgnoreCase(bedNumber)) {
                return bed;
            }
        }

        return null;
    }

    public void displayWardLayout() {

        System.out.println("\n========== WARD LAYOUT ==========");

        for (int i = 0; i < beds.length; i++) {

            beds[i].display();

            if ((i + 1) % 5 == 0) {
                System.out.println();
            }
        }
    }

    public void displayAvailableBeds() {

        System.out.println("\n========== AVAILABLE BEDS ==========");

        boolean found = false;

        for (Bed bed : beds) {

            if (!bed.isOccupied()) {
                System.out.print(bed.getBedNumber() + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available beds.");
        }

        System.out.println();
    }

    public void displayOccupiedBeds() {

        System.out.println("\n========== OCCUPIED BEDS ==========");

        boolean found = false;

        for (Bed bed : beds) {

            if (bed.isOccupied()) {

                System.out.println(
                    bed.getBedNumber() +
                    " -> Patient ID: " +
                    bed.getPatientID()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No occupied beds.");
        }
    }

    

    public void displayReports() {

        System.out.println("\n========== HOSPITAL REPORTS ==========");

        System.out.println("Total Registered Patients: "
                + patients.size());

        System.out.println("Total Occupied Beds: "
                + getOccupiedBedCount());

        System.out.println("Total Available Beds: "
                + getAvailableBedCount());

        System.out.printf("Ward Occupancy: %.2f%%%n",
                getOccupancyPercentage());
    }

    public int getOccupiedBedCount() {

        int count = 0;

        for (Bed bed : beds) {

            if (bed.isOccupied()) {
                count++;
            }
        }

        return count;
    }

    public int getAvailableBedCount() {
        return 20 - getOccupiedBedCount();
    }

    public double getOccupancyPercentage() {

        return (getOccupiedBedCount() / 20.0) * 100;
    }

    // =========================
    // SORTING
    // =========================

    public void sortBySurname() {

        patients.sort(
            Comparator.comparing(
                Patient::getLastName,
                String.CASE_INSENSITIVE_ORDER
            )
        );
    }

    public void sortByPatientID() {

        patients.sort(
            Comparator.comparing(
                Patient::getPatientID,
                String.CASE_INSENSITIVE_ORDER
            )
        );
    }
}