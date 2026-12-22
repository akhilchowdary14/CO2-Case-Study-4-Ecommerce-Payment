package q5;

import java.util.HashSet;
import java.util.Set;

/** Q5: Defective UPI implementation and a contract-compliant redesign. */
public class DefectiveAndFixedUpiDemo {
    enum Status { SUCCESS, FAILED }
    record Receipt(String orderId, Status status) {}

    static class BuggyUpiProcessor {
        private double total;
        Receipt processPayment(String orderId, double amount) {
            total += amount;                 // BUG: state changes before validation
            if (amount <= 0) return null;     // BUG: violates non-null receipt contract
            return new Receipt(orderId, null); // BUG: status is not SUCCESS or FAILED
        }
        double getTotal() { return total; }
    }

    static class FixedUpiProcessor {
        private double total;
        private final Set<String> paidOrders = new HashSet<>();

        Receipt processPayment(String orderId, double amount) {
            // 1. Validate before changing state.
            if (orderId == null || orderId.isBlank() || amount <= 0 || amount > 100_000)
                throw new IllegalArgumentException("Invalid orderId or amount");
            if (paidOrders.contains(orderId))
                throw new IllegalStateException("Order already paid");

            // 2. Update state only after validation.
            paidOrders.add(orderId);
            total += amount;
            return new Receipt(orderId, Status.SUCCESS);
        }
        double getTotal() { return total; }
    }

    public static void main(String[] args) {
        BuggyUpiProcessor buggy = new BuggyUpiProcessor();
        Receipt bad = buggy.processPayment("ORD-BAD", -500);
        System.out.println("Buggy receipt: " + bad);
        System.out.println("Buggy total (negative): " + buggy.getTotal());

        FixedUpiProcessor fixed = new FixedUpiProcessor();
        System.out.println("\nFixed receipt: " + fixed.processPayment("ORD-101", 500));
        System.out.println("Fixed total: " + fixed.getTotal());
        try {
            fixed.processPayment("ORD-101", 500);
        } catch (IllegalStateException ex) {
            System.out.println("Duplicate blocked: " + ex.getMessage());
        }
    }
}
