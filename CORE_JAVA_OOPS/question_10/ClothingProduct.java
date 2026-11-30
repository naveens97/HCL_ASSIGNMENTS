public class ClothingProduct extends Product {
    public ClothingProduct(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    public double calculateDiscount() {
        return price * 0.20;
    }
}
