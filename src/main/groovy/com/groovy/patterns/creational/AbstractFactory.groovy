package com.groovy.patterns.creational

interface AbstractProductA {
    void execute()
}

interface AbstractProductB {
    void execute()
}

class ProductA1 implements AbstractProductA {
    @Override
    void execute() {
        println "Executing Product A1"
    }
}

class ProductA2 implements AbstractProductB {
    @Override
    void execute() {
        println "Executing Product A2"
    }
}

class ProductB1 implements AbstractProductA {
    @Override
    void execute() {
        println "Executing Product B1"
    }
}

class ProductB2 implements AbstractProductB {
    @Override
    void execute() {
        println "Executing Product B2"
    }
}

interface AbstractFactory {
    ProductA createProductA()
    ProductB createProductB()
}

class Factory1 extends AbstractFactory {

    @Override
    ProductA createProductA() {
        new ProductA1()
    }

    @Override
    ProductB createProductB() {
        new ProductB1()
    }
}

class Factory2 extends AbstractFactory {

    @Override
    ProductA createProductA() {
        new ProductA2()
    }

    @Override
    ProductB createProductB() {
        new ProductB2()
    }
}

// Usage
AbstractFactory factory = new Factory1()

def productA = factory.createProductA()
def productB = factory.createProductB()

productA.execute()
productB.execute()