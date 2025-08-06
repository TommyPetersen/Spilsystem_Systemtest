import spock.lang.*

class ProeveSpec extends Specification {
    def "minimum af #a og #b er #c"() {
        expect:
            Math.min(a, b) == c

        where:
            a | b || c
            3 | 7 || 3
            5 | 4 || 4
            9 | 9 || 9
    }
}
