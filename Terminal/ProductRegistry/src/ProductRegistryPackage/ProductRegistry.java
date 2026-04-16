package ProductRegistryPackage;

import java.util.Locale;
import java.util.Scanner;

public class ProductRegistry {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);
        var scanner = new Scanner(System.in);

        System.out.print("Enter how many products will be registered: ");
        Product[] products = new Product[scanner.nextInt()];
        scanner.nextLine();

        System.out.println();
        for (byte index=0; index<products.length; index++) {
            products[index] = createNewProduct(scanner);
        }

        showAllProducts(products);

        System.out.printf(
            "The average price of %s is $%.2f",
            (products.length == 1) ? "this product": "these prodcts",
            getAveragePrice(products)
        );

        scanner.close();
    }

    public static Product createNewProduct(Scanner scanner) {
        System.out.print("Enter the product's name: ");
        String name = scanner.nextLine();

        System.out.print("Enter the product's price: ");
        float price = scanner.nextFloat();
        scanner.nextLine();

        return new Product(name, price);
    }

    public static void showAllProducts(Product[] products) {
        System.out.println();

        for (byte index=0; index<products.length; index++) {
            products[index].getProductInformation();
        }
    }

    public static float getAveragePrice(Product[] products) {
        float sumOfPrices = 0f;

        for (byte index=0; index<products.length; index++) {
            sumOfPrices += products[index].getPrice();
        }

        return sumOfPrices/products.length;
    }
}
