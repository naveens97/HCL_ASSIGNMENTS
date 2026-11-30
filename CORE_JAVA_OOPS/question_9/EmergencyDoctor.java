public class EmergencyDoctor extends Doctor {
    public EmergencyDoctor() {
        super(1500.0);
    }

    public String getDoctorType() {
        return "Emergency Doctor";
    }

    public double calculateTotalBill(double testCharges) {
        return consultationCharge + testCharges;
    }
}
