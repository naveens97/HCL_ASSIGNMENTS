public class GroceryProduct extends Product {
    public GroceryProduct(int productId, String productName, double price) {
        super(productId, productName, price);
    }

    public double calculateDiscount() {
        return price * 0.05;
    }
}
