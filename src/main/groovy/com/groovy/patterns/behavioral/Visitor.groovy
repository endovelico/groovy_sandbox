package com.groovy.patterns.behavioral

interface Element {
    void accept(Visitor visitor)
}

interface Visitor {
    void visit(File file)
    void visit(Folder folder)
}

class File implements Element {

    String name
    int size

    File(String name, int size) {
        this.name = name
        this.size = size
    }

    @Override
    void accept(Visitor visitor) {
        visitor.visit(this)
    }
}

class Folder implements Element {

    String name
    List<Element> elements = []

    Folder(String name) {
        this.name = name
    }

    void add(Element element) {
        elements << element
    }

    @Override
    void accept(Visitor visitor) {
        visitor.visit(this)

        elements.each { element ->
            element.accept(visitor)
        }
    }
}

class SizeVisitor extends Visitor {

    int totalSize = 0

    @Override
    void visit(File file) {
        totalSize += file.size
    }

    @Override
    void visit(Folder folder) {
        println "Visiting folder: ${folder.name}"
    }
}

class PrintVisitor extends Visitor {

    @Override
    void visit(File file) {
        println "File: ${file.name}"
    }

    @Override
    void visit(Folder folder) {
        println "Folder: ${folder.name}"
    }
}

// Build structure
def root = new Folder("Root")
def documents = new Folder("Documents")

documents.add(new File("resume.pdf", 100))
documents.add(new File("report.pdf", 200))

root.add(documents)
root.add(new File("readme.txt", 50))

// Use SizeVisitor
def sizeVisitor = new SizeVisitor()
root.accept(sizeVisitor)

println "Total size: ${sizeVisitor.totalSize}"

// Use PrintVisitor
def printVisitor = new PrintVisitor()
root.accept(printVisitor)