package q1;

import java.util.HashSet;
import java.util.Set;

/** Q1: Contract for an e-commerce payment processor. */
public class PaymentContractDemo {
    enum Status { SUCCESS, FAILED }

    record Receipt(String orderId, Status status) {}

    interface PaymentProcessor {
        // Invariants: totalProcessedAmount >= 0; each successful order is unique.
        // Preconditions: valid, unpaid orderId; amount > 0 and within limit.
        // Postconditions: non-null receipt; status is SUCCESS or FAILED.
        Receipt processPayment(String orderId, double amount);
        boolean isOrderPaid(String orderId);
        double getTotalProcessedAmount();
    }

    static class BasicPaymentProcessor implements PaymentProcessor {
        private final Set<String> paidOrders = new HashSet<>();
        private double total;
        private static final double MAX_TXN_LIMIT = 100_000;

        public Receipt processPayment(String orderId, double amount) {
            if (orderId == null || orderId.isBlank() || amount <= 0 || amount > MAX_TXN_LIMIT)
                throw new IllegalArgumentException("Invalid orderId or amount");
            if (paidOrders.contains(orderId))
                throw new IllegalStateException("Order already paid");
            paidOrders.add(orderId);
            total += amount;
            return new Receipt(orderId, Status.SUCCESS);
        }
        public boolean isOrderPaid(String id) { return paidOrders.contains(id); }
        public double getTotalProcessedAmount() { return total; }
    }

    public static void main(String[] args) {
        PaymentProcessor p = new BasicPaymentProcessor();
        Receipt r = p.processPayment("ORD-101", 500);
        System.out.println("Receipt: " + r);
        System.out.println("Order paid: " + p.isOrderPaid("ORD-101"));
        System.out.println("Total processed: " + p.getTotalProcessedAmount());
    }
}
