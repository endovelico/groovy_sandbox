package org.example.model

import groovy.transform.EqualsAndHashCode

@EqualsAndHashCode
class Person {

    String name
    int id

    String toString() { "($name, $priority, $startDate, $endDate)" }
}
