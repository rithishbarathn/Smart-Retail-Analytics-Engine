public class Level4Test {
    public static void main(String[] args) {
        int electronicsCount = 3;
        double electronicsPrice = 1899;

        int clothingCount = 4;
        double clothingPrice = 750;

        int groceryCount = 6;
        double groceryPrice = 175;

        boolean flashSale = true;
        boolean hasLoyalty = true;

        double electronicsTotal = electronicsCount * electronicsPrice;
        double clothingTotal = clothingCount * clothingPrice;
        double groceryTotal = groceryCount * groceryPrice;

        double subtotal = electronicsTotal + clothingTotal + groceryTotal;

        double freeItemValue = (electronicsCount / 3) * electronicsPrice;

        double bundleDiscount = (clothingCount * 150) + (groceryCount * 20);
        double cappedBundleDiscount =
                bundleDiscount < subtotal * 0.15 ? bundleDiscount : subtotal * 0.15;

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

        if (flashSale) promoFlags |= 1;

        if (hasLoyalty && electronicsCount > 0 && clothingCount > 0 && groceryCount > 0) {
            promoFlags |= 2;
        }

        System.out.println("Level 4 Test");
        System.out.printf("Subtotal Expected: 9747.00, Got: %.2f%n", subtotal);
        System.out.printf("Final Payable Expected: 5787.39, Got: %.2f%n", finalTotal);
        System.out.println("Promo Flags Expected: 0b11, Got: 0b"
                + String.format("%2s", Integer.toBinaryString(promoFlags)).replace(' ', '0'));
    }
}