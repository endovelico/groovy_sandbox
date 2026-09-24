package com.groovy.patterns.creational

class BuilderProduct {

    String name
    String type
    int price
    boolean available

    @Override
    String toString() {
        "Product{name='$name', type='$type', price=$price, available=$available}"
    }
}

class Builder {

    private final BuilderProduct product = new BuilderProduct()

    Builder name(String name) {
        product.name = name
        this
    }

    Builder type(String type) {
        product.type = type
        this
    }

    Builder price(int price) {
        product.price = price
        this
    }

    Builder available(boolean available) {
        product.available = available
        this
    }

    BuilderProduct build() {
        product
    }
}

// Usage
def product = new Builder()
        .name("Laptop")
        .type("Electronics")
        .price(1200)
        .available(true)
        .build()

println product