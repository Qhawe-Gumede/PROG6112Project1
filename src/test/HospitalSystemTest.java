import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HospitalSystemTest {

    // Test 1: Register a patient
    @Test
    public void testRegisterPatient() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient = new Patient(
                "P001",
                "John",
                "Smith",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        assertTrue(hospital.registerPatient(patient));
        assertNotNull(hospital.searchPatient("P001"));
    }


    // Test 2: Search for a patient
    @Test
    public void testSearchPatient() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient = new Patient(
                "P002",
                "Sarah",
                "Jones",
                25,
                "Female",
                "Fever",
                PatientCategory.EMERGENCY
        );

        hospital.registerPatient(patient);

        Patient result = hospital.searchPatient("P002");

        assertNotNull(result);
        assertEquals("Sarah", result.getFirstName());
    }


    // Test 3: Update patient details
    @Test
    public void testUpdatePatient() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient = new Patient(
                "P003",
                "Peter",
                "Brown",
                40,
                "Male",
                "Headache",
                PatientCategory.OUTPATIENT
        );

        hospital.registerPatient(patient);

        boolean updated = hospital.updatePatient(
                "P003",
                "Michael",
                "Brown",
                41,
                "Male",
                "Migraine"
        );

        assertTrue(updated);

        Patient result = hospital.searchPatient("P003");

        assertEquals("Michael", result.getFirstName());
        assertTrue(result.getAge() == 41);
        assertEquals("Migraine", result.getMedicalCondition());
    }


    // Test 4: Delete a patient
    @Test
    public void testDeletePatient() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient = new Patient(
                "P004",
                "David",
                "Wilson",
                35,
                "Male",
                "Cold",
                PatientCategory.OUTPATIENT
        );

        hospital.registerPatient(patient);

        assertTrue(hospital.deletePatient("P004"));

        assertNull(hospital.searchPatient("P004"));
    }


    // Test 5: Allocate a bed
    @Test
    public void testAllocateBed() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient = new Inpatient(
                "P005",
                "James",
                "Miller",
                50,
                "Male",
                "Broken leg",
                PatientCategory.INPATIENT,
                "Ward 1",
                "Not Allocated"
        );

        hospital.registerPatient(patient);

        assertTrue(hospital.allocateBed("P005", "B01"));
        assertTrue(hospital.getOccupiedBedCount() == 1);
    }


    // Test 6: Release a bed
    @Test
    public void testReleaseBed() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient = new Inpatient(
                "P006",
                "Mary",
                "Taylor",
                45,
                "Female",
                "Injury",
                PatientCategory.INPATIENT,
                "Ward 1",
                "Not Allocated"
        );

        hospital.registerPatient(patient);

        hospital.allocateBed("P006", "B01");

        assertTrue(hospital.releaseBed("P006"));

        assertTrue(hospital.getOccupiedBedCount() == 0);
        assertTrue(hospital.getAvailableBedCount() == 20);
    }


    // Test 7: Prevent duplicate Patient IDs
    @Test
    public void testPreventDuplicatePatientID() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient1 = new Patient(
                "P007",
                "John",
                "Smith",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        Patient patient2 = new Patient(
                "P007",
                "Peter",
                "Jones",
                40,
                "Male",
                "Fever",
                PatientCategory.EMERGENCY
        );

        assertTrue(hospital.registerPatient(patient1));

        // Same Patient ID should not be allowed
        assertFalse(hospital.registerPatient(patient2));
    }


    // Test 8: Prevent allocating an occupied bed
    @Test
    public void testPreventOccupiedBedAllocation() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient1 = new Inpatient(
                "P008",
                "Tom",
                "Green",
                30,
                "Male",
                "Injury",
                PatientCategory.INPATIENT,
                "Ward 1",
                "Not Allocated"
        );

        Patient patient2 = new Inpatient(
                "P009",
                "Lisa",
                "White",
                28,
                "Female",
                "Illness",
                PatientCategory.INPATIENT,
                "Ward 1",
                "Not Allocated"
        );

        hospital.registerPatient(patient1);
        hospital.registerPatient(patient2);

        assertTrue(hospital.allocateBed("P008", "B01"));

        // B01 is already occupied
        assertFalse(hospital.allocateBed("P009", "B01"));
    }


    // Test 9: Prevent bed allocation when all beds are occupied
    @Test
    public void testPreventAllocationWhenAllBedsOccupied() {

        HospitalSystem hospital = new HospitalSystem();

        // Fill all 20 beds
        for (int i = 1; i <= 20; i++) {

            String patientID = "P" + String.format("%03d", i);
            String bedNumber = "B" + String.format("%02d", i);

            Patient patient = new Inpatient(
                    patientID,
                    "Patient",
                    "Test" + i,
                    20 + i,
                    "Male",
                    "Condition",
                    PatientCategory.INPATIENT,
                    "Ward 1",
                    "Not Allocated"
            );

            hospital.registerPatient(patient);

            assertTrue(
                    hospital.allocateBed(patientID, bedNumber)
            );
        }

        // Create another inpatient
        Patient extraPatient = new Inpatient(
                "P021",
                "Extra",
                "Patient",
                30,
                "Female",
                "Condition",
                PatientCategory.INPATIENT,
                "Ward 1",
                "Not Allocated"
        );

        hospital.registerPatient(extraPatient);

        // There should be no bed available
        assertFalse(
                hospital.allocateBed("P021", "B01")
        );

        assertTrue(hospital.getOccupiedBedCount() == 20);
        assertTrue(hospital.getAvailableBedCount() == 0);
    }


    // Test 10: Sort patients by surname
    @Test
    public void testSortPatientsBySurname() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient1 = new Patient(
                "P100",
                "John",
                "Zulu",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        Patient patient2 = new Patient(
                "P101",
                "Sarah",
                "Adams",
                25,
                "Female",
                "Fever",
                PatientCategory.OUTPATIENT
        );

        hospital.registerPatient(patient1);
        hospital.registerPatient(patient2);

        hospital.sortBySurname();

        Patient firstPatient = hospital.searchPatient("P101");

        assertEquals("Adams", firstPatient.getLastName());
    }


    // Test 11: Sort patients by Patient ID
    @Test
    public void testSortPatientsByPatientID() {

        HospitalSystem hospital = new HospitalSystem();

        Patient patient1 = new Patient(
                "P200",
                "John",
                "Smith",
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );

        Patient patient2 = new Patient(
                "P150",
                "Sarah",
                "Jones",
                25,
                "Female",
                "Fever",
                PatientCategory.OUTPATIENT
        );

        hospital.registerPatient(patient1);
        hospital.registerPatient(patient2);

        hospital.sortByPatientID();

        Patient firstPatient = hospital.searchPatient("P150");

        assertEquals("P150", firstPatient.getPatientID());
    }

    private void assertEquals(String adams, String lastName) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
