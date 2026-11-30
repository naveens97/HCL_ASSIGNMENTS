public class UpiPayment implements Payment {
    public double calculateFee(double amount) {
        return amount * 0.005;
    }
}
