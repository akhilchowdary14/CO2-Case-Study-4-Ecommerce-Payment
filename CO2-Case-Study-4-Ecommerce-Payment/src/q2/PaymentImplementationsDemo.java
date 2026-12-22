package q2;

import java.util.HashSet;
import java.util.Set;

/** Q2: Three implementations of the PaymentProcessor contract. */
public class PaymentImplementationsDemo {
    enum Status { SUCCESS, FAILED }
    record Receipt(String orderId, Status status) {}

    interface PaymentProcessor {
        Receipt processPayment(String orderId, double amount);
    }

    static abstract class BaseProcessor implements PaymentProcessor {
        protected final Set<String> paidOrders = new HashSet<>();
        protected double total;
        protected Receipt success(String id, double amount) {
            if (id == null || id.isBlank() || amount <= 0)
                throw new IllegalArgumentException("Invalid order or amount");
            if (paidOrders.contains(id)) throw new IllegalStateException("Duplicate payment");
            paidOrders.add(id);
            total += amount;
            return new Receipt(id, Status.SUCCESS);
        }
    }

    static class CreditCardProcessor extends BaseProcessor {
        public Receipt processPayment(String id, double amount) {
            if (amount > 200_000) throw new IllegalArgumentException("Card limit exceeded");
            return success(id, amount);
        }
    }

    static class UpiProcessor extends BaseProcessor {
        public Receipt processPayment(String id, double amount) {
            if (amount > 100_000) throw new IllegalArgumentException("UPI limit exceeded");
            return success(id, amount);
        }
    }

    static class NetBankingProcessor extends BaseProcessor {
        public Receipt processPayment(String id, double amount) {
            // A real implementation would validate a bank session and balance here.
            return success(id, amount);
        }
    }

    public static void main(String[] args) {
        PaymentProcessor[] methods = {
            new CreditCardProcessor(), new UpiProcessor(), new NetBankingProcessor()
        };
        String[] names = {"Credit Card", "UPI", "Net Banking"};
        for (int i = 0; i < methods.length; i++) {
            System.out.println(names[i] + ": " + methods[i].processPayment("ORD-" + (i + 1), 500));
        }
    }
}
