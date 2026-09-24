package com.groovy.patterns.behavioral

interface Iterator {
    boolean hasNext()
    Object next()
}

class Collection {

    private final List<String> items = []

    void add(String item) {
        items << item
    }

    Iterator iterator() {
        new CollectionIterator(items)
    }
}

class CollectionIterator extends Iterator {

    private final List<String> items
    private int position = 0

    CollectionIterator(List<String> items) {
        this.items = items
    }

    @Override
    boolean hasNext() {
        position < items.size()
    }

    @Override
    Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException()
        }

        items[position++]
    }
}

// Usage
def collection = new Collection()

collection.add("Item 1")
collection.add("Item 2")
collection.add("Item 3")

def iterator = collection.iterator()

while (iterator.hasNext()) {
    println iterator.next()
}