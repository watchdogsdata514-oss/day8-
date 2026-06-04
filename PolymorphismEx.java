class Payment {
    void pay(double amount) {
        System.out.println("Paid " + amount + " using cash.");
    }

    // Overloaded method (Compile-time Polymorphism)
    void pay(double amount, String receiverName) {
        System.out.println("Paid " + amount + " in cash to " + receiverName);
    }
}

class CardPayment extends Payment {
    // Overridden method (Runtime Polymorphism)
    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit/Debit Card.");
    }
}

class UPIPayment extends Payment {
    // Overridden method (Runtime Polymorphism)
    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI.");
    }
}

public class PolymorphismEx {
    // Method showing polymorphic argument behavior
    static void processPayment(Payment p, double amount) {
        p.pay(amount);
    }

    public static void main(String[] args) {
        Payment cash = new Payment();
        Payment card = new CardPayment();
        Payment upi = new UPIPayment();

        System.out.println("--- Compile-time Polymorphism (Overloading) ---");
        cash.pay(500);
        cash.pay(500, "Amit");

        System.out.println("\n--- Runtime Polymorphism (Overriding) ---");
        processPayment(cash, 1000);
        processPayment(card, 2500);
        processPayment(upi, 750);
    }
}
