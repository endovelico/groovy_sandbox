package com.groovy.patterns.creational

class Protoype implements Cloneable {

    String some_field

    Protoype clone() {
        return (Protoype) super.clone()
    }
}

// Create the original object
def proto1 = new Protoype(some_field: "Alice")

// Create a prototype/copy
def proto2 = proto1.clone()

proto2.some_field = "Bob"

println proto1.name  // Alice
println proto2.name  // Bob

assert proto1.is(proto2) == false
