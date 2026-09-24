package com.groovy.patterns.creational

class Singleton {

    private static final Singleton INSTANCE = new Singleton()

    private Singleton() {
        // Prevent external instantiation
    }

    static Singleton getInstance() {
        return INSTANCE
    }

    void doSomething() {
        println "Singleton is working"
    }
}

// Usage
def instance1 = Singleton.instance
def instance2 = Singleton.instance

assert instance1.is(instance2)

instance1.doSomething()