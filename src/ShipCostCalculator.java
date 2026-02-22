import java.util.Scanner;

public class ShipCostCalculator {
    public static void main(String[] args) {


        Scanner in = new Scanner(System.in);

        double itemPrice;
        double shippingCost;
        double totalPrice;

        final double FREE_SHIPPING_THRESHOLD = 100.00;
        final double SHIPPING_RATE           = 0.02;

        System.out.print("Enter the price of the item: $");
        itemPrice = in.nextDouble();

        // Determine shipping cost
        if (itemPrice >= FREE_SHIPPING_THRESHOLD) {
            shippingCost = 0.00;
        } else {
            shippingCost = itemPrice * SHIPPING_RATE;
        }

        totalPrice = itemPrice + shippingCost;

        System.out.println("\n=== Shipping Cost Summary ===");
        System.out.printf("Item price:     $%.2f%n", itemPrice);
        System.out.printf("Shipping cost:  $%.2f%n", shippingCost);
        System.out.printf("Total price:    $%.2f%n", totalPrice);

        if (shippingCost == 0) {
            System.out.println("Shipping is FREE on orders of $100 or more!");
        }

        in.close();
    }
}