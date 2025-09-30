import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double itemPrice = 0.0;
        final double SHIP_RATE = .02;
        final double FREE_SHIP_THRESHOLD = 100.00;
        double shipCost = 0.0;
        double totalCost = 0.0;
        String trash = "";

        Scanner in = new Scanner(System.in);

        System.out.print("Enter the item price: ");
        if (in.hasNextDouble()) {
            itemPrice = in.nextDouble();
            in.nextLine();
            if (itemPrice >= FREE_SHIP_THRESHOLD) {
                shipCost = 0.0;
                totalCost = itemPrice;
            } else {
                shipCost = itemPrice * SHIP_RATE;
                totalCost = itemPrice + shipCost;
            }
            System.out.printf("Item price: $%.2f\n", itemPrice);
            System.out.printf("Shipping cost: $%.2f\n", shipCost);
            System.out.printf("Total cost: $%.2f\n", totalCost);
        }
        else {
            trash = in.nextLine();
            System.out.println(trash + " is not a valid price!");
            System.out.println("Run the program again with a valid price.");
            System.exit(0);
        }
    }
}