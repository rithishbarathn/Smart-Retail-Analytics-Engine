public class Level2Test {
    public static void main(String[] args) {
        double basePrice = 999;
        int currentCustomers = 145;
        int storeCapacity = 200;
        int inventory = 7;
        int loyaltyYears = 3;
        int hour = 20;

        double trafficRatio = (double) currentCustomers / storeCapacity;
        double trafficFactor = 1 + trafficRatio * 0.5;

        if (trafficRatio > 0.7) {
            trafficFactor *= 1.2;
        }

        double inventoryFactor =
                inventory < 10 ? 1.15 :
                inventory > 100 ? 0.95 : 1.0;

        double hourFactor =
                (hour >= 19 || hour <= 6) ? 1.1 : 1.0;

        double loyaltyDiscount = Math.min(loyaltyYears * 2, 15);

        double finalPrice = basePrice * trafficFactor * inventoryFactor * hourFactor;
        finalPrice *= (1 - loyaltyDiscount / 100);

        System.out.println("Level 2 Test");
        System.out.printf("Final Price Expected: 1942.23, Got: %.2f%n", finalPrice);
    }
}