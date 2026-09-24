package com.groovy.patterns.behavioral

interface Observer {
    void update(String message)
}

class Subject {

    private final List<Observer> observers = []

    void addObserver(Observer observer) {
        observers << observer
    }

    void removeObserver(Observer observer) {
        observers.remove(observer)
    }

    void notifyObservers(String message) {
        observers.each { observer ->
            observer.update(message)
        }
    }
}

class ObserverA extends Observer {

    @Override
    void update(String message) {
        println "ObserverA received: $message"
    }
}

class ObserverB extends Observer {

    @Override
    void update(String message) {
        println "ObserverB received: $message"
    }
}

// Usage
def subject = new Subject()

def observerA = new ObserverA()
def observerB = new ObserverB()

subject.addObserver(observerA)
subject.addObserver(observerB)

subject.notifyObservers("Something changed!")

subject.removeObserver(observerB)

subject.notifyObservers("Another change!")