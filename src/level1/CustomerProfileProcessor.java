package level1;

import java.util.Scanner;

public class CustomerProfileProcessor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer ID: ");
        String customerId = sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Membership Status: ");
        String membershipStatus = sc.nextLine();

        System.out.print("Enter Store Visits: ");
        int storeVisits = sc.nextInt();

        System.out.print("Enter Total Spent: ");
        double totalSpent = sc.nextDouble();

        if (age < 0 || age > 120) {
            System.out.println("Invalid age");
            sc.close();
            return;
        }

        if (storeVisits < 0) {
            System.out.println("Invalid store visits");
            sc.close();
            return;
        }

        if (totalSpent < 0) {
            System.out.println("Invalid total spent");
            sc.close();
            return;
        }

        boolean isPremium =
                (totalSpent > 5000 && storeVisits > 5)
                || membershipStatus.equalsIgnoreCase("Gold");

        String discountEligibility =
                age > 60 ? "Senior Discount"
                : age < 25 ? "Youth Offer"
                : "Standard";

        double spendPerVisit = storeVisits == 0 ? 0 : totalSpent / storeVisits;

        System.out.println("\nWelcome " + customerName + "!");
        System.out.println("Customer ID: " + customerId);
        System.out.println("Tier: " + membershipStatus);
        System.out.println("Premium Eligible: " + isPremium);
        System.out.println("Discount: " + discountEligibility);
        System.out.printf("You spend Rs.%.2f per visit.%n", spendPerVisit);

        sc.close();
    }
}