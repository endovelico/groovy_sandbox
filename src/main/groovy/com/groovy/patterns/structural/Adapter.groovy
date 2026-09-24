package com.groovy.patterns.structural

interface PaymentProcessor {
    void pay(double amount)
}

class ModernPaymentProcessor implements PaymentProcessor {

    @Override
    void pay(double amount) {
        println "Processing payment of $amount"
    }
}

// Existing class with an incompatible interface
class LegacyPaymentSystem {

    void makePayment(double value) {
        println "Legacy payment system processing $value"
    }
}

// Adapter
class Adapter implements PaymentProcessor {

    private final LegacyPaymentSystem legacyPaymentSystem

    Adapter(LegacyPaymentSystem legacyPaymentSystem) {
        this.legacyPaymentSystem = legacyPaymentSystem
    }

    @Override
    void pay(double amount) {
        legacyPaymentSystem.makePayment(amount)
    }
}

// Usage
PaymentProcessor processor =
        new Adapter(new LegacyPaymentSystem())

processor.pay(100.0)
