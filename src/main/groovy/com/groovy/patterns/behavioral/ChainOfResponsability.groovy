package com.groovy.patterns.behavioral

abstract class Handler {

    protected Handler next

    Handler setNext(Handler next) {
        this.next = next
        return next
    }

    abstract void handle(double amount)
}

class Manager extends Handler {

    @Override
    void handle(double amount) {
        if (amount <= 1000) {
            println "Manager approved $amount"
        } else if (next != null) {
            next.handle(amount)
        }
    }
}

class Director extends Handler {

    @Override
    void handle(double amount) {
        if (amount <= 10000) {
            println "Director approved $amount"
        } else if (next != null) {
            next.handle(amount)
        }
    }
}

class CEO extends Handler {

    @Override
    void handle(double amount) {
        println "CEO approved $amount"
    }
}

// Build the chain
def manager = new Manager()
def director = new Director()
def ceo = new CEO()

manager
        .setNext(director)
        .setNext(ceo)

// Usage
manager.handle(500)
manager.handle(5000)
manager.handle(50000)
