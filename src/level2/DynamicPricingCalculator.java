package level2;

import java.util.Scanner;

public class DynamicPricingCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Base Price: ");
        double basePrice = sc.nextDouble();

        System.out.print("Enter Current Customers: ");
        int currentCustomers = sc.nextInt();

        System.out.print("Enter Store Capacity: ");
        int storeCapacity = sc.nextInt();

        System.out.print("Enter Inventory: ");
        int inventory = sc.nextInt();

        System.out.print("Enter Loyalty Years: ");
        int loyaltyYears = sc.nextInt();

        System.out.print("Enter Hour: ");
        int hour = sc.nextInt();

        if (basePrice < 0 || currentCustomers < 0 || storeCapacity <= 0 ||
            inventory < 0 || loyaltyYears < 0 || hour < 0 || hour > 23) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        double trafficRatio = (double) currentCustomers / storeCapacity;

        double trafficFactor = 1 + trafficRatio * 0.5;

        if (trafficRatio > 0.7) {
            trafficFactor = trafficFactor * 1.2;
        }

        double inventoryFactor =
                inventory < 10 ? 1.15
                : inventory > 100 ? 0.95
                : 1.0;

        double hourOfDayFactor =
                (hour >= 19 || hour <= 6) ? 1.1 : 1.0;

        double loyaltyDiscount = loyaltyYears * 2;

        if (loyaltyDiscount > 15) {
            loyaltyDiscount = 15;
        }

        double finalPrice = basePrice
                * trafficFactor
                * inventoryFactor
                * hourOfDayFactor;

        finalPrice = finalPrice * (1 - loyaltyDiscount / 100);

        if (loyaltyYears > 5) {
            finalPrice = Math.floor(finalPrice);
        } else if (loyaltyYears < 1) {
            finalPrice = Math.ceil(finalPrice);
        }

        System.out.println("\nDynamic Pricing Result");
        System.out.printf("Traffic Ratio: %.2f%n", trafficRatio);
        System.out.printf("Traffic Factor: %.2f%n", trafficFactor);
        System.out.printf("Inventory Factor: %.2f%n", inventoryFactor);
        System.out.printf("Hour Factor: %.2f%n", hourOfDayFactor);
        System.out.printf("Loyalty Discount: %.2f%%%n", loyaltyDiscount);
        System.out.printf("Final Price: Rs.%.2f%n", finalPrice);

        sc.close();
    }
}