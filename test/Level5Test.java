public class Level5Test {
    public static void main(String[] args) {
        double avgTransactionValue = 6000;
        double transactionFrequency = 5;
        double daysSinceLastPurchase = 50;
        double supportTickets = 4;
        double returnRate = 0.35;
        double avgBrowsingTimeMins = 20;
        double newsletterOpenRate = 0.25;
        int paymentFailureCount = 2;
        boolean seasonalCustomer = true;
        boolean hasSubscription = false;

        double riskScore =
                (1 - Math.min(1, transactionFrequency / 30)) * 0.25
                + (Math.min(1, daysSinceLastPurchase / 60)) * 0.20
                + (Math.min(1, supportTickets / 5)) * 0.15
                + returnRate * 0.15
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

        if (transactionFrequency < 10) riskMask |= 1;
        if (daysSinceLastPurchase > 30) riskMask |= 2;
        if (supportTickets >= 3) riskMask |= 4;
        if (returnRate > 0.3) riskMask |= 8;
        if (avgBrowsingTimeMins < 30) riskMask |= 16;
        if (paymentFailureCount > 0) riskMask |= 32;

        System.out.println("Level 5 Test");
        System.out.printf("Risk Score Expected: 1.05, Got: %.2f%n", riskScore);
        System.out.println("Risk Level Expected: Critical, Got: " + riskLevel);
        System.out.println("Risk Mask Expected: 0b111111, Got: 0b"
                + String.format("%6s", Integer.toBinaryString(riskMask)).replace(' ', '0'));
    }
}