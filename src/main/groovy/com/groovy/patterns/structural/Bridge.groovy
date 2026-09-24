package com.groovy.patterns.structural

interface Device {
    void turnOn()
    void turnOff()
    void setVolume(int volume)
}

class TV implements Device {

    @Override
    void turnOn() {
        println "TV turned on"
    }

    @Override
    void turnOff() {
        println "TV turned off"
    }

    @Override
    void setVolume(int volume) {
        println "TV volume set to $volume"
    }
}

class Radio implements Device {

    @Override
    void turnOn() {
        println "Radio turned on"
    }

    @Override
    void turnOff() {
        println "Radio turned off"
    }

    @Override
    void setVolume(int volume) {
        println "Radio volume set to $volume"
    }
}

abstract class Bridge {

    protected final Device device

    Bridge(Device device) {
        this.device = device
    }

    abstract void turnOn()
    abstract void turnOff()

    void volumeUp() {
        device.setVolume(10)
    }
}

class BasicBridge extends Bridge {

    BasicBridge(Device device) {
        super(device)
    }

    @Override
    void turnOn() {
        device.turnOn()
    }

    @Override
    void turnOff() {
        device.turnOff()
    }
}

// Usage
def tvBridge = new BasicBridge(new TV())
tvBridge.turnOn()
tvBridge.volumeUp()
tvBridge.turnOff()

def radioBridge = new BasicBridge(new Radio())
radioBridge.turnOn()
radioBridge.volumeUp()
radioBridge.turnOff()