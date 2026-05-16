package com.coffeeshop.structural.adapter;

import com.coffeeshop.behavioral.strategy.PaymentStrategy;

/**
 * Adapter that wraps an {@link ExternalPaymentGateway} to conform to the
 * {@link PaymentStrategy} interface.
 * <p>
 * <strong>Pattern:</strong> Adapter (GoF) — Adapter role (Object Adapter)<br>
 * <strong>Intent:</strong> Convert the interface of a class into another
 * interface clients expect.
 * <p>
 * Without this adapter, {@code ExternalPaymentGateway} could not be used
 * polymorphically alongside {@link com.coffeeshop.behavioral.strategy.CreditCardPayment},
 * {@link com.coffeeshop.behavioral.strategy.CashPayment}, or
 * {@link com.coffeeshop.behavioral.strategy.MobileWalletPayment}.
 * The adapter translates {@link #pay(double)} into
 * {@code gateway.sendPayment(cardNumber, amount, "USD")}.
 */
public class PaymentAdapter implements PaymentStrategy {

    private final ExternalPaymentGateway gateway;
    private final String cardNumber;

    public PaymentAdapter(ExternalPaymentGateway gateway, String cardNumber) {
        this.gateway = gateway;
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        String txnId = gateway.sendPayment(cardNumber, amount, "USD");
        System.out.println("  [Adapter] Payment processed via external gateway.");
        System.out.println("  [Adapter] Transaction ID: " + txnId);
    }
}
