package com.groovy.patterns.creational

interface Product {
    void execute()
}

class ProductA implements Product {
    @Override
    void execute() {
        println "Executing Product A"
    }
}

class ProductB implements Product {
    @Override
    void execute() {
        println "Executing Product B"
    }
}

class Factory {

    static Product createProduct(String type) {
        switch (type.toLowerCase()) {
            case "a":
                return new ProductA()
            case "b":
                return new ProductB()
            default:
                throw new IllegalArgumentException(
                        "Unknown product type: $type"
                )
        }
    }
}

// Usage
def productA = Factory.createProduct("a")
def productB = Factory.createProduct("b")

productA.execute()
productB.execute()