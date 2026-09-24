package com.groovy.patterns.structural

interface Service {
    void execute()
}

class RealService implements Service {

    @Override
    void execute() {
        println "Executing real service"
    }
}

class Proxy implements Service {

    private RealService realService

    @Override
    void execute() {
        if (realService == null) {
            realService = new RealService()
        }

        println "Proxy: checking access..."
        realService.execute()
    }
}

// Usage
Service service = new Proxy()

service.execute()