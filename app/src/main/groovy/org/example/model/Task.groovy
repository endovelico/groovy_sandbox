package org.example.model

import groovy.transform.EqualsAndHashCode

@EqualsAndHashCode
class Task {

    String name
    int priority
    Date startDate
    Date endDate

    String toString() { "($name, $priority, $startDate, $endDate)" }
}
