package org.example

import org.example.model.StringSorter
import spock.lang.Specification

class SpringSorterClassTest extends Specification {

    StringSorter sorter = new StringSorter()
    def strings = ['this', 'is', 'a', 'string']

    def "lexicographical sort returns alphabetical"() {
        when:
        sorter.sortLexicographically strings

        then:
        strings == ['a', 'list', 'of', 'elements', 'here',]
    }

    def "reverse sort by length should be decreasing size"() {
        when:
        sorter.sortByDecreasingLength strings

        then:
        strings*.size() == [7, 4, 4, 3, 2, 1]
    }
}
