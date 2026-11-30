public class ElectronicsProduct extends Product {
    public ElectronicsProduct(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    public double calculateDiscount() {
        return price * 0.12;
    }
}
