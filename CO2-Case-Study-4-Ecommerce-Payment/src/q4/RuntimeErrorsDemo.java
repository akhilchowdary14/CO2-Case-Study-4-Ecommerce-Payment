package q4;

/** Q4: Examples of caller-side and implementer-side contract violations. */
public class RuntimeErrorsDemo {
    enum Status { SUCCESS, FAILED }
    record Receipt(String orderId, Status status) {}

    interface PaymentProcessor { Receipt processPayment(String orderId, double amount); }

    static class SafeProcessor implements PaymentProcessor {
        private final java.util.Set<String> paid = new java.util.HashSet<>();
        public Receipt processPayment(String id, double amount) {
            if (id == null || id.isBlank() || amount <= 0)
                throw new IllegalArgumentException("Invalid orderId or amount");
            if (!paid.add(id)) throw new IllegalStateException("Order already paid");
            return new Receipt(id, Status.SUCCESS);
        }
    }

    public static void main(String[] args) {
        PaymentProcessor processor = new SafeProcessor();

        // Caller violation: null orderId / non-positive amount.
        try {
            processor.processPayment(null, 100);
        } catch (IllegalArgumentException ex) {
            System.out.println("Caller input error: " + ex.getMessage());
        }

        // Valid payment.
        System.out.println(processor.processPayment("ORD-10", 250));

        // Duplicate payment attempt.
        try {
            processor.processPayment("ORD-10", 250);
        } catch (IllegalStateException ex) {
            System.out.println("Duplicate-payment protection: " + ex.getMessage());
        }

        System.out.println("\nImplementer-side examples to detect in testing:");
        System.out.println("1. Returning null receipt violates the non-null postcondition.");
        System.out.println("2. Charging twice violates unique order payment.");
        System.out.println("3. Updating total with a negative amount violates total >= 0.");
    }
}
