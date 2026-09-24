package com.groovy.patterns.structural

class CPU {

    void freeze() {
        println "CPU frozen"
    }

    void execute() {
        println "CPU executing"
    }
}

class Memory {

    void load() {
        println "Memory loaded"
    }
}

class HardDrive {

    void read() {
        println "Reading from hard drive"
    }
}

class Facade {

    private final CPU cpu
    private final Memory memory
    private final HardDrive hardDrive

    Facade() {
        cpu = new CPU()
        memory = new Memory()
        hardDrive = new HardDrive()
    }

    void start() {
        cpu.freeze()
        hardDrive.read()
        memory.load()
        cpu.execute()
    }
}

// Usage
def computer = new Facade()

computer.start()