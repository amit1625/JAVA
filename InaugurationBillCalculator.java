import java.util.Scanner;

public class InaugurationBillCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double totalBill = 0;

        System.out.print("Enter the number of items: ");
        int numberOfItems = scanner.nextInt();

        for (int i = 1; i <= numberOfItems; i++) {
            System.out.print("Enter the price of item " + i + ": ");
            double price = scanner.nextDouble();

            if (price <= 50) {
                System.out.println("Item " + i + " is free as part of the inauguration offer.");
            } else {
                totalBill += price;
            }
        }

        System.out.printf("\nTotal bill amount after offer: ₹%.2f\n", totalBill);
        scanner.close();
    }
}
