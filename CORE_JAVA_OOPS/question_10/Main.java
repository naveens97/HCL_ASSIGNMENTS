import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int productType = scan.nextInt();
        int productId = scan.nextInt();
        String productName = scan.next();
        double price = scan.nextDouble();
        Product product;
        if (productType == 1) {
            product = new ElectronicsProduct(productId, productName, price);
        } else if (productType == 2) {
            product = new ClothingProduct(productId, productName, price);
        } else {
            product = new GroceryProduct(productId, productName, price);
        }
        System.out.println("Product ID: " + product.getProductId());
        System.out.println("Product Name: " + product.getProductName());
        System.out.printf("Discount: %.2f\n", product.calculateDiscount());
        System.out.printf("Final Price: %.2f\n", product.calculateFinalPrice());
    }
}
