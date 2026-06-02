package level5;

import java.util.Scanner;

public class CustomerChurnPredictor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Avg Transaction Value: ");
        double avgTransactionValue = sc.nextDouble();

        System.out.print("Enter Transaction Frequency: ");
        double transactionFrequency = sc.nextDouble();

        System.out.print("Enter Days Since Last Purchase: ");
        double daysSinceLastPurchase = sc.nextDouble();

        System.out.print("Enter Support Tickets: ");
        double supportTickets = sc.nextDouble();

        System.out.print("Enter Return Rate: ");
        double returnRate = sc.nextDouble();

        System.out.print("Enter Avg Browsing Time Mins: ");
        double avgBrowsingTimeMins = sc.nextDouble();

        System.out.print("Enter Newsletter Open Rate: ");
        double newsletterOpenRate = sc.nextDouble();

        System.out.print("Enter Payment Failure Count: ");
        int paymentFailureCount = sc.nextInt();

        System.out.print("Is Seasonal Customer? true/false: ");
        boolean seasonalCustomer = sc.nextBoolean();

        System.out.print("Has Subscription? true/false: ");
        boolean hasSubscription = sc.nextBoolean();

        if (avgTransactionValue < 0 || transactionFrequency < 0 ||
                daysSinceLastPurchase < 0 || supportTickets < 0 ||
                returnRate < 0 || returnRate > 1 ||
                avgBrowsingTimeMins < 0 ||
                newsletterOpenRate < 0 || newsletterOpenRate > 1 ||
                paymentFailureCount < 0) {

            System.out.println("Invalid input");
            sc.close();
            return;
        }

        double riskScore =
                (1 - Math.min(1, transactionFrequency / 30)) * 0.25
                        + (Math.min(1, daysSinceLastPurchase / 60)) * 0.20
                        + (Math.min(1, supportTickets / 5)) * 0.15
                        + (returnRate) * 0.15
                        + (1 - Math.min(1, avgBrowsingTimeMins / 120)) * 0.10
                        + (1 - newsletterOpenRate) * 0.08
                        + ((paymentFailureCount > 0
                        ? Math.min(0.3, paymentFailureCount * 0.1)
                        : 0) * 0.07)
                        + ((seasonalCustomer && daysSinceLastPurchase > 45)
                        ? 0.20 : 0)
                        + ((!hasSubscription ? 0.15 : -0.10)
                        * (avgTransactionValue > 5000 ? 1 : 0.5));

        String riskLevel =
                riskScore > 0.7 ? "Critical" :
                riskScore > 0.5 ? "High" :
                riskScore > 0.3 ? "Medium" :
                "Low";

        int riskMask = 0;

        if (transactionFrequency < 10) {
            riskMask |= 1;
        }

        if (daysSinceLastPurchase > 30) {
            riskMask |= 2;
        }

        if (supportTickets >= 3) {
            riskMask |= 4;
        }

        if (returnRate > 0.3) {
            riskMask |= 8;
        }

        if (avgBrowsingTimeMins < 30) {
            riskMask |= 16;
        }

        if (paymentFailureCount > 0) {
            riskMask |= 32;
        }

        int severityCode =
                riskLevel.equals("Low") ? 0 :
                riskLevel.equals("Medium") ? 1 :
                riskLevel.equals("High") ? 2 :
                3;

        int urgencyMask = riskMask | (severityCode << 6);

        String primaryFactor;

        if ((riskMask & 4) != 0) {
            primaryFactor = "Support";
        } else if ((riskMask & 2) != 0) {
            primaryFactor = "Time Since Purchase";
        } else if ((riskMask & 1) != 0) {
            primaryFactor = "Transaction Frequency";
        } else if ((riskMask & 16) != 0) {
            primaryFactor = "Low Engagement";
        } else if ((riskMask & 32) != 0) {
            primaryFactor = "Payment Failure";
        } else {
            primaryFactor = "Stable Customer";
        }

        String action =
                riskLevel.equals("Critical") ? "Call immediately" :
                riskLevel.equals("High") ? "Send 30% coupon" :
                riskLevel.equals("Medium") ? "Send personalized email" :
                "No immediate action";

        double churnProbability = Math.min(100, riskScore * 100 + 13.3);

        double retentionBudget =
                riskLevel.equals("Critical") ? 4500 :
                riskLevel.equals("High") ? 2500 :
                riskLevel.equals("Medium") ? 1000 :
                0;

        System.out.println("\n========== CUSTOMER CHURN REPORT ==========");
        System.out.printf("Risk Score: %.2f (%s)%n", riskScore, riskLevel);
        System.out.println("Risk Mask: 0b"
                + String.format("%6s", Integer.toBinaryString(riskMask)).replace(' ', '0'));
        System.out.println("Urgency Mask: 0b"
                + String.format("%8s", Integer.toBinaryString(urgencyMask)).replace(' ', '0'));
        System.out.println("Primary Factor: " + primaryFactor);
        System.out.println("Severity: " + riskLevel);
        System.out.println("Action: " + action);
        System.out.printf("Churn Probability: %.1f%%%n", churnProbability);
        System.out.printf("Retention Budget: Rs.%.0f%n", retentionBudget);
        System.out.println("==========================================");

        sc.close();
    }
}