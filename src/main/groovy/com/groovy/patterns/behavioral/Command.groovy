package com.groovy.patterns.behavioral

interface Command {
    void execute()
}

class Light {

    void turnOn() {
        println "Light turned on"
    }

    void turnOff() {
        println "Light turned off"
    }
}

class TurnOnCommand extends Command {

    private final Light light

    TurnOnCommand(Light light) {
        this.light = light
    }

    @Override
    void execute() {
        light.turnOn()
    }
}

class TurnOffCommand extends Command {

    private final Light light

    TurnOffCommand(Light light) {
        this.light = light
    }

    @Override
    void execute() {
        light.turnOff()
    }
}

class Remote {

    private Command command

    void setCommand(Command command) {
        this.command = command
    }

    void pressButton() {
        command.execute()
    }
}

// Usage
def light = new Light()
def remote = new Remote()

remote.setCommand(new TurnOnCommand(light))
remote.pressButton()

remote.setCommand(new TurnOffCommand(light))
remote.pressButton()