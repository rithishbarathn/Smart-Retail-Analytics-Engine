public class Level1Test {
    public static void main(String[] args) {
        int age = 22;
        double totalSpent = 3450.8884444;
        int storeVisits = 14;
        String membershipStatus = "ELITE";

        boolean isPremium =
                (totalSpent > 5000 && storeVisits > 5)
                || membershipStatus.equalsIgnoreCase("Gold");

        String discountEligibility =
                age > 60 ? "Senior Discount"
                : age < 25 ? "Youth Offer"
                : "Standard";

        double spendPerVisit = storeVisits == 0 ? 0 : totalSpent / storeVisits;

        System.out.println("Level 1 Test");
        System.out.println("Premium Expected: false, Got: " + isPremium);
        System.out.println("Discount Expected: Youth Offer, Got: " + discountEligibility);
        System.out.printf("Spend Expected: 246.49, Got: %.2f%n", spendPerVisit);
    }
}