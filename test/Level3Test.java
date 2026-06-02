public class Level3Test {

    public static void main(String[] args) {

        int stock = 18;
        int safetyStock = 20;
        int dailySalesRate = 15;
        int leadTimeDays = 2;
        boolean isSeasonal = true;
        boolean discountActive = false;

        boolean needsReorder =
                (stock <= safetyStock)
                || (isSeasonal && stock <= dailySalesRate * 3)
                || (discountActive && stock <= 20);

        boolean urgentReorder =
                (stock <= dailySalesRate * 2)
                && (leadTimeDays > 3)
                && !(discountActive && stock > 10);

        int urgencyMask = 0;

        if (stock < 10)
            urgencyMask |= 1;

        if (isSeasonal)
            urgencyMask |= 2;

        if (discountActive)
            urgencyMask |= 4;

        if (leadTimeDays > 5)
            urgencyMask |= 8;

        double reorderQuantity =
                Math.max(stock * 0.5, dailySalesRate * 3)
                * (isSeasonal ? 2 : 1);

        System.out.println("Level 3 Test");
        System.out.println("Needs Reorder Expected: true, Got: " + needsReorder);
        System.out.println("Urgent Expected: false, Got: " + urgentReorder);
        System.out.printf("Quantity Expected: 90, Got: %.0f%n", reorderQuantity);

        System.out.println("Mask Expected: 0b0010, Got: 0b"
                + String.format("%4s",
                Integer.toBinaryString(urgencyMask))
                .replace(' ', '0'));
    }
}