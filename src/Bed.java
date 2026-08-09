public class Bed {

    private String bedNumber;
    private boolean occupied;
    private String patientID;

    public Bed(String bedNumber) {
        this.bedNumber = bedNumber;
        this.occupied = false;
        this.patientID = "";
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public String getPatientID() {
        return patientID;
    }

    public void allocateBed(String patientID) {

        occupied = true;
        this.patientID = patientID;
    }

    public void releaseBed() {

        occupied = false;
        patientID = "";
    }

    public void display() {

        if (occupied) {
            System.out.print("[" + bedNumber + "*] ");
        } else {
            System.out.print("[" + bedNumber + "] ");
        }
    }
}