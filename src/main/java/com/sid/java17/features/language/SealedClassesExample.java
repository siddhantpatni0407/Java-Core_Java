package com.sid.java17.features.language;

/**
 * Java 17: sealed types restrict the classes allowed to extend or implement them.
 */
public class SealedClassesExample {
    sealed interface Payment permits CardPayment, UpiPayment {
    }

    record CardPayment(String lastFourDigits) implements Payment {
    }

    record UpiPayment(String upiId) implements Payment {
    }

    static String describe(Payment payment) {
        if (payment instanceof CardPayment card) return "Card ending " + card.lastFourDigits();
        if (payment instanceof UpiPayment upi) return "UPI: " + upi.upiId();
        throw new IllegalStateException("Unexpected payment type");
    }

    public static void main(String[] args) {
        System.out.println(describe(new CardPayment("1234")));
        System.out.println(describe(new UpiPayment("user@bank")));
    }
}
