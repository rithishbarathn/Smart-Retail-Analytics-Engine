package level4;

import java.util.Scanner;

public class CheckoutPromoEngine {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Electronics Count: ");
        int electronicsCount = sc.nextInt();

        System.out.print("Enter Electronics Unit Price: ");
        double electronicsPrice = sc.nextDouble();

        System.out.print("Enter Clothing Count: ");
        int clothingCount = sc.nextInt();

        System.out.print("Enter Clothing Unit Price: ");
        double clothingPrice = sc.nextDouble();

        System.out.print("Enter Grocery Count: ");
        int groceryCount = sc.nextInt();

        System.out.print("Enter Grocery Unit Price: ");
        double groceryPrice = sc.nextDouble();

        System.out.print("Is Weekend Flash Sale? true/false: ");
        boolean flashSale = sc.nextBoolean();

        System.out.print("Has Loyalty? true/false: ");
        boolean hasLoyalty = sc.nextBoolean();

        if (electronicsCount < 0 || clothingCount < 0 || groceryCount < 0 ||
                electronicsPrice < 0 || clothingPrice < 0 || groceryPrice < 0) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        double electronicsTotal = electronicsCount * electronicsPrice;
        double clothingTotal = clothingCount * clothingPrice;
        double groceryTotal = groceryCount * groceryPrice;

        double subtotal = electronicsTotal + clothingTotal + groceryTotal;

        double minElecPrice = electronicsPrice;
        double freeItemValue = (electronicsCount / 3) * minElecPrice;

        double bundleDiscount = (clothingCount * 150) + (groceryCount * 20);
        double cappedBundleDiscount = bundleDiscount < subtotal * 0.15
                ? bundleDiscount
                : subtotal * 0.15;

        double flashLoyaltyDiscount =
                (flashSale && !hasLoyalty)
                        ? subtotal * 0.20
                        : (flashSale && hasLoyalty)
                        ? subtotal * 0.25
                        : 0;

        double electronicsGST = (electronicsTotal - freeItemValue) * 0.18;
        double clothingGST = clothingTotal * 0.12;
        double groceryGST = groceryTotal * 0.05;

        double totalGST = electronicsGST + clothingGST + groceryGST;

        double finalTotal = subtotal
                - cappedBundleDiscount
                - flashLoyaltyDiscount
                - freeItemValue
                + totalGST;

        int promoFlags = 0;

        if (flashSale) {
            promoFlags |= 1;
        }

        if (hasLoyalty && electronicsCount > 0 && clothingCount > 0 && groceryCount > 0) {
            promoFlags |= 2;
        }

        System.out.println("\n========== CHECKOUT BILL ==========");
        System.out.printf("Subtotal: Rs.%.2f%n", subtotal);
        System.out.printf("Bundle Discount: -Rs.%.2f%n", cappedBundleDiscount);
        System.out.printf("B3G1 Electronics: -Rs.%.2f%n", freeItemValue);
        System.out.printf("Flash/Loyalty Discount: -Rs.%.2f%n", flashLoyaltyDiscount);
        System.out.printf("GST: +Rs.%.2f%n", totalGST);
        System.out.printf("Final Payable: Rs.%.2f%n", finalTotal);
        System.out.println("Promotion Flags: 0b"
                + String.format("%2s", Integer.toBinaryString(promoFlags)).replace(' ', '0'));
        System.out.println("===================================");

        sc.close();
    }
}