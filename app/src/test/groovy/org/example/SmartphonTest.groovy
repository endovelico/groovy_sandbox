package org.example

import org.example.contained_objects.Smartphone
import org.junit.Test

class SmartphoneTest {

    Smartphone sp = new Smartphone();

    @Test
    void testPhone() {
        assert 'dialing 5555-1234' == sp.dial('555-1234')
    }

    @Test
    void testCamera() {
        assert 'taking pictures' == sp.takePicture()
    }

}
