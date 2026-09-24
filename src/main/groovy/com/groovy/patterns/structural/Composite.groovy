package com.groovy.patterns.structural

interface Component {
    void execute()
}

class Leaf implements Component {

    private final String name

    Leaf(String name) {
        this.name = name
    }

    @Override
    void execute() {
        println "Executing $name"
    }
}

class Composite implements Component {

    private final String name
    private final List<Component> components = []

    Composite(String name) {
        this.name = name
    }

    void add(Component component) {
        components << component
    }

    void remove(Component component) {
        components.remove(component)
    }

    @Override
    void execute() {
        println "Executing $name"

        components.each { component ->
            component.execute()
        }
    }
}

// Usage
def file1 = new Leaf("File 1")
def file2 = new Leaf("File 2")
def file3 = new Leaf("File 3")

def folder1 = new Composite("Folder 1")
folder1.add(file1)
folder1.add(file2)

def folder2 = new Composite("Folder 2")
folder2.add(file3)
folder2.add(folder1)

folder2.execute()