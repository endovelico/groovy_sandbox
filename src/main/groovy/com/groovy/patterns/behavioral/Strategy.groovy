package com.groovy.patterns.behavioral

interface Strategy {
    void pay(double amount)
}

class CreditCardStrategy extends Strategy {

    @Override
    void pay(double amount) {
        println "Paying $amount with credit card"
    }
}

class PayPalStrategy extends Strategy {

    @Override
    void pay(double amount) {
        println "Paying $amount with PayPal"
    }
}

class BankTransferStrategy extends Strategy {

    @Override
    void pay(double amount) {
        println "Paying $amount with bank transfer"
    }
}

class Payment {

    private Strategy strategy

    Payment(Strategy strategy) {
        this.strategy = strategy
    }

    void setStrategy(Strategy strategy) {
        this.strategy = strategy
    }

    void pay(double amount) {
        strategy.pay(amount)
    }
}

// Usage
def payment = new Payment(new CreditCardStrategy())
payment.pay(100.0)

payment.setStrategy(new PayPalStrategy())
payment.pay(100.0)

payment.setStrategy(new BankTransferStrategy())
payment.pay(100.0)