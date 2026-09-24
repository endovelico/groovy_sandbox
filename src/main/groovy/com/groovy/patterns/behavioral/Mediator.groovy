package com.groovy.patterns.behavioral

interface Mediator {
    void send(String message, User sender)
}

class ChatRoom extends Mediator {

    private final List<User> users = []

    void addUser(User user) {
        users << user
    }

    @Override
    void send(String message, User sender) {
        users
                .findAll { it != sender }
                .each { it.receive(message, sender) }
    }
}

class User {

    private final String name
    private final Mediator mediator

    User(String name, Mediator mediator) {
        this.name = name
        this.mediator = mediator
    }

    void send(String message) {
        mediator.send(message, this)
    }

    void receive(String message, User sender) {
        println "$name received from ${sender.name}: $message"
    }
}

// Usage
def chatRoom = new ChatRoom()

def alice = new User("Alice", chatRoom)
def bob = new User("Bob", chatRoom)
def charlie = new User("Charlie", chatRoom)

chatRoom.addUser(alice)
chatRoom.addUser(bob)
chatRoom.addUser(charlie)

alice.send("Hello everyone!")
bob.send("Hi Alice!")