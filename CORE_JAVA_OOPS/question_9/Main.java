import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int doctorType = scan.nextInt();
        double testCharges = scan.nextDouble();
        Doctor doctor;
        if (doctorType == 1) {
            doctor = new GeneralPhysician();
        } else if (doctorType == 2) {
            doctor = new Specialist();
        } else {
            doctor = new EmergencyDoctor();
        }
        System.out.println("Doctor Type: " + doctor.getDoctorType());
        System.out.printf("Consultation Charge: %.2f\n", doctor.consultationCharge);
        System.out.printf("Test Charges: %.2f\n", testCharges);
        System.out.printf("Total Bill: %.2f\n", doctor.calculateTotalBill(testCharges));
    }
}
