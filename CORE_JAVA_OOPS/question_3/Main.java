import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int paymentType = scan.nextInt();
        double amount = scan.nextDouble();
        Payment payment;
        if (paymentType == 1) {
            payment = new CreditCardPayment();
        } else if (paymentType == 2) {
            payment = new UpiPayment();
        } else {
            payment = new WalletPayment();
        }
        double fee = payment.calculateFee(amount);
        double finalAmount = amount + fee;
        System.out.printf("Payment Amount: %.2f\n", amount);
        System.out.printf("Transaction Fee: %.2f\n", fee);
        System.out.printf("Final Amount: %.2f\n", finalAmount);
    }
}
