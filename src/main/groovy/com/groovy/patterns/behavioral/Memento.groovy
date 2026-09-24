package com.groovy.patterns.behavioral

class Memento {

    private final String content

    Memento(String content) {
        this.content = content
    }

    String getContent() {
        content
    }
}

class Document {

    private String content

    void write(String content) {
        this.content = content
    }

    String getContent() {
        content
    }

    Memento save() {
        new Memento(content)
    }

    void restore(Memento memento) {
        content = memento.content
    }
}

class History {

    private final List<Memento> mementos = []

    void save(Memento memento) {
        mementos << memento
    }

    Memento undo() {
        if (mementos.isEmpty()) {
            throw new IllegalStateException("No history available")
        }

        mementos.removeLast()
    }
}

// Usage
def document = new Document()
def history = new History()

document.write("Version 1")
history.save(document.save())

document.write("Version 2")
history.save(document.save())

document.write("Version 3")

println document.content

document.restore(history.undo())

println document.content

document.restore(history.undo())

println document.content
