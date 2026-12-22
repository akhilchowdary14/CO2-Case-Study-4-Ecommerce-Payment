package q3;

/** Q3: Reusable contract checks shared by every implementation. */
public class ContractTestingDemo {
    enum Status { SUCCESS, FAILED }
    record Receipt(String orderId, Status status) {}

    interface PaymentProcessor {
        Receipt processPayment(String orderId, double amount);
        boolean isOrderPaid(String orderId);
        double getTotalProcessedAmount();
    }

    static class DemoProcessor implements PaymentProcessor {
        private final java.util.Set<String> paid = new java.util.HashSet<>();
        private double total;
        public Receipt processPayment(String id, double amount) {
            if (id == null || id.isBlank() || amount <= 0)
                throw new IllegalArgumentException("Invalid input");
            if (paid.contains(id)) throw new IllegalStateException("Already paid");
            paid.add(id);
            total += amount;
            return new Receipt(id, Status.SUCCESS);
        }
        public boolean isOrderPaid(String id) { return paid.contains(id); }
        public double getTotalProcessedAmount() { return total; }
    }

    // This method can be reused for every implementation by passing its instance.
    static void verifyContract(PaymentProcessor processor) {
        double before = processor.getTotalProcessedAmount();
        Receipt receipt = processor.processPayment("TEST-1", 200);
        assert receipt != null : "Receipt must not be null";
        assert receipt.status() == Status.SUCCESS || receipt.status() == Status.FAILED;
        assert processor.isOrderPaid("TEST-1") : "Successful order must be recorded";
        assert processor.getTotalProcessedAmount() == before + 200 : "Total must increase";
        try {
            processor.processPayment("TEST-1", 200);
            throw new AssertionError("Duplicate payment should be rejected");
        } catch (IllegalStateException expected) {
            System.out.println("Duplicate payment correctly rejected.");
        }
    }

    public static void main(String[] args) {
        verifyContract(new DemoProcessor());
        System.out.println("All contract checks passed.");
        System.out.println("Run with: java -ea -cp out q3.ContractTestingDemo");
    }
}
