package com.coffeeshop.structural.adapter;

/**
 * Simulates an external (legacy / third-party) payment gateway with an
 * incompatible interface.
 * <p>
 * <strong>Pattern:</strong> Adapter (GoF) — Adaptee role<br>
 * <strong>Intent:</strong> Convert the interface of a class into another
 * interface clients expect.
 * <p>
 * This class has a {@code sendPayment(cardNumber, amount, currency)} signature
 * that does not match the {@link com.coffeeshop.behavioral.strategy.PaymentStrategy}
 * interface ({@code pay(amount)}). The {@link PaymentAdapter} bridges the gap.
 */
public class ExternalPaymentGateway {

    /**
     * Processes a payment through the external system.
     *
     * @param cardNumber the payer's card number
     * @param amount     the amount to charge
     * @param currency   the currency code (e.g., "USD")
     * @return a transaction identifier string
     */
    public String sendPayment(String cardNumber, double amount, String currency) {
        return "TXN-" + System.currentTimeMillis() + "-" + (int) (Math.random() * 10000);
    }
}
