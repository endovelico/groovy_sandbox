package com.groovy.patterns.structural

class Character {

    final String symbol
    final String font
    final int size

    Character(String symbol, String font, int size) {
        this.symbol = symbol
        this.font = font
        this.size = size
    }

    void display(int x, int y) {
        println "Displaying '$symbol' at ($x, $y)"
    }
}

class FlyweightFactory {

    private final Map<String, Character> characters = [:]

    Character getCharacter(String symbol, String font, int size) {
        String key = "$symbol:$font:$size"

        if (!characters.containsKey(key)) {
            characters[key] = new Character(symbol, font, size)
        }

        characters[key]
    }
}

// Usage
def factory = new FlyweightFactory()

def character1 = factory.getCharacter("A", "Arial", 12)
def character2 = factory.getCharacter("A", "Arial", 12)
def character3 = factory.getCharacter("B", "Arial", 12)

character1.display(10, 20)
character2.display(30, 40)
character3.display(50, 60)

assert character1.is(character2)
assert !character1.is(character3)