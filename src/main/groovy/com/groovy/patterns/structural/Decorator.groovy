package com.groovy.patterns.structural

interface Coffee {
    double cost()
    String description()
}

class SimpleCoffee implements Coffee {

    @Override
    double cost() {
        2.00
    }

    @Override
    String description() {
        "Simple Coffee"
    }
}

abstract class Decorator implements Coffee {

    protected final Coffee coffee

    Decorator(Coffee coffee) {
        this.coffee = coffee
    }
}

class MilkDecorator extends Decorator {

    MilkDecorator(Coffee coffee) {
        super(coffee)
    }

    @Override
    double cost() {
        coffee.cost() + 0.50
    }

    @Override
    String description() {
        "${coffee.description()}, Milk"
    }
}

class SugarDecorator extends Decorator {

    SugarDecorator(Coffee coffee) {
        super(coffee)
    }

    @Override
    double cost() {
        coffee.cost() + 0.20
    }

    @Override
    String description() {
        "${coffee.description()}, Sugar"
    }
}

// Usage
Coffee coffee = new SimpleCoffee()

coffee = new MilkDecorator(coffee)
coffee = new SugarDecorator(coffee)

println coffee.description()
println "Cost: ${coffee.cost()}"