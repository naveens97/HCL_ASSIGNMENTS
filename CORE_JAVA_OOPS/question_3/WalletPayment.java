public class WalletPayment implements Payment {
    public double calculateFee(double amount) {
        return amount * 0.01;
    }
}
