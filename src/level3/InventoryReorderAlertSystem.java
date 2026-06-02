package level3;

import java.util.Scanner;

public class InventoryReorderAlertSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Product ID: ");
        String productId = sc.nextLine();

        System.out.print("Enter Stock: ");
        int stock = sc.nextInt();

        System.out.print("Enter Safety Stock: ");
        int safetyStock = sc.nextInt();

        System.out.print("Enter Daily Sales Rate: ");
        int dailySalesRate = sc.nextInt();

        System.out.print("Enter Lead Time Days: ");
        int leadTimeDays = sc.nextInt();

        System.out.print("Is Seasonal Product? (true/false): ");
        boolean isSeasonal = sc.nextBoolean();

        System.out.print("Is Discount Active? (true/false): ");
        boolean discountActive = sc.nextBoolean();

        // Validation
        if (stock < 0 || safetyStock < 0 || dailySalesRate < 0 || leadTimeDays < 0) {
            System.out.println("Invalid Input");
            sc.close();
            return;
        }

        // Reorder Logic
        boolean needsReorder =
                (stock <= safetyStock)
                        || (isSeasonal && stock <= dailySalesRate * 3)
                        || (discountActive && stock <= 20);

        // Updated Urgent Logic
        boolean urgentReorder =
                (stock <= dailySalesRate * 2)
                        && (leadTimeDays > 3)
                        && !(discountActive && stock > 10);

        // Bitwise Urgency Encoding
        int urgencyMask = 0;

        // Bit 0: Critical stock
        if (stock < 10) {
            urgencyMask |= 1;
        }

        // Bit 1: Seasonal urgency
        if (isSeasonal) {
            urgencyMask |= 2;
        }

        // Bit 2: Discount demand spike
        if (discountActive) {
            urgencyMask |= 4;
        }

        // Bit 3: Lead time > 5 days
        if (leadTimeDays > 5) {
            urgencyMask |= 8;
        }

        // Updated Reorder Quantity Formula
        double reorderQuantity =
                Math.max(stock * 0.5, dailySalesRate * 3)
                        * (isSeasonal ? 2 : 1);

        // XOR Logic
        boolean priorityShipping = isSeasonal ^ discountActive;

        System.out.println("\n========== INVENTORY REPORT ==========");
        System.out.println("Product ID: " + productId);
        System.out.println("Current Stock: " + stock);

        if (urgentReorder) {
            System.out.println("Action: URGENT REORDER!");
            System.out.printf("Reorder Quantity: %.0f%n", reorderQuantity);
        } else if (needsReorder) {
            System.out.println("Action: Reorder");
            System.out.printf("Reorder Quantity: %.0f%n", reorderQuantity);
        } else {
            System.out.println("Action: No Action Required");
        }

        System.out.println("Urgency Mask: 0b"
                + String.format("%4s",
                Integer.toBinaryString(urgencyMask))
                .replace(' ', '0'));

        if (priorityShipping) {
            System.out.println("Suggestion: Priority Shipping Recommended");
        }

        System.out.println("=====================================");

        sc.close();
    }
}