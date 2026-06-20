package org.example.contained_objects

class Smartphone {

    @Delegate Camera camera = new Camera()
    @Delegate Phone phone = new Phone()
}
