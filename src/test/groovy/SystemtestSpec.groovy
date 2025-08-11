import org.springframework.http.ResponseEntity
import org.springframework.web.client.RestClient
import spock.lang.Specification
import groovy.json.JsonSlurper

class SystemtestSpec extends Specification {
    def "spilsystem"() {
        given:
            RestClient restClient = RestClient.create()
                .mutate()
                .build()
            JsonSlurper jsonSlurper = new JsonSlurper()

        when:
            ResponseEntity<String> resultatAfInitialiseringAfAnmoder = restClient.get()
                .uri('http://localhost:2000/initialiserAnmoder')
                .retrieve()
                .toEntity(String.class)
            String bodyStringFraInitialiseringAfAnmoder = resultatAfInitialiseringAfAnmoder.body
            Object bodyJsonFraInitialiseringAfAnmoder = jsonSlurper.parseText(bodyStringFraInitialiseringAfAnmoder)

        then:
            resultatAfInitialiseringAfAnmoder != null
            resultatAfInitialiseringAfAnmoder.statusCode.value() == 200
            bodyJsonFraInitialiseringAfAnmoder != null
            bodyJsonFraInitialiseringAfAnmoder.data != null
            bodyJsonFraInitialiseringAfAnmoder.data[0] == 'Ok'

        when:
            String postBodyTilFastsaettelseAfUdvaelgelse = "{\"dommer\": \"http://localhost:${dommerensPortnummer}\", \"spiller1\": \"http://localhost:${spiller1sPortnummer}\", \"spiller2\": \"http://localhost:${spiller2sPortnummer}\"}"
            ResponseEntity<String> resultatAfFastsaettelseAfUdvaelgelse = restClient.post()
                .uri('http://localhost:2000/fastsaetUdvaelgelse')
                .header('Content-Type', 'application/json')
                .body(postBodyTilFastsaettelseAfUdvaelgelse)
                .retrieve()
                .toEntity(String.class)
            String bodyStringFraFastsaettelseAfUdvaelgelse = resultatAfFastsaettelseAfUdvaelgelse.body
            Object bodyJsonFraFastsaettelseAfUdvaelgelse = jsonSlurper.parseText(bodyStringFraFastsaettelseAfUdvaelgelse)

        then:
            resultatAfFastsaettelseAfUdvaelgelse != null
            resultatAfFastsaettelseAfUdvaelgelse.statusCode.value() == 200
            bodyJsonFraFastsaettelseAfUdvaelgelse != null
            bodyJsonFraFastsaettelseAfUdvaelgelse.data != null
            bodyJsonFraFastsaettelseAfUdvaelgelse.data[0] == 'fastsaettelseOk'

        when:
            ResponseEntity<String> resultatAfInitialiseringAfSpil = restClient.get()
                .uri('http://localhost:4000/initialiserSpil')
                .retrieve()
                .toEntity(String.class)
            String bodyStringFraInitialiseringAfSpil = resultatAfInitialiseringAfSpil.body
            Object bodyJsonFraInitialiseringAfSpil = jsonSlurper.parseText(bodyStringFraInitialiseringAfSpil)

        then:
            resultatAfInitialiseringAfSpil != null
            resultatAfInitialiseringAfSpil.statusCode.value() == 200
            bodyJsonFraInitialiseringAfSpil != null
            bodyJsonFraInitialiseringAfSpil.data != null
            bodyJsonFraInitialiseringAfSpil.data[0] == 'Ok'

        when:
            String postBodyTilFastsaettelseAfAnmoder = '{"_kommentar-anmoder: 2000": "Customers/customers.anmoder-til-spilsystem","anmoder": "http://localhost:2000"}'
            ResponseEntity<String> resultatAfFastsaettelseAfAnmoder = restClient.post()
                .uri('http://localhost:4000/fastsaetAnmoder')
                .header('Content-Type', 'application/json')
                .body(postBodyTilFastsaettelseAfAnmoder)
                .retrieve()
                .toEntity(String.class)
            String bodyStringFraFastsaettelseAfAnmoder = resultatAfFastsaettelseAfAnmoder.body
            Object bodyJsonFraFastsaettelseAfAnmoder = jsonSlurper.parseText(bodyStringFraFastsaettelseAfAnmoder)

        then:
            resultatAfFastsaettelseAfAnmoder != null
            resultatAfFastsaettelseAfAnmoder.statusCode.value() == 200
            bodyJsonFraFastsaettelseAfAnmoder != null
            bodyJsonFraFastsaettelseAfAnmoder.data != null
            bodyJsonFraFastsaettelseAfAnmoder.data[0] == 'Ok'

        when:
            ResponseEntity<String> resultatAfAnmodningOmSpil = restClient.get()
                .uri('http://localhost:4000/anmodOmSpil')
                .retrieve()
                .toEntity(String.class)
            String bodyStringFraAnmodningOmSpil = resultatAfAnmodningOmSpil.body
            Object bodyJsonFraAnmodningOmSpil = jsonSlurper.parseText(bodyStringFraAnmodningOmSpil)

        then:
            resultatAfAnmodningOmSpil != null
            resultatAfAnmodningOmSpil.statusCode.value() == 200
            bodyJsonFraAnmodningOmSpil != null
            bodyJsonFraAnmodningOmSpil.data != null
            bodyJsonFraAnmodningOmSpil.data[0] == '{:status "spilOK"}'

        where:
            dommerensPortnummer | spiller1sPortnummer | spiller2sPortnummer | Kommentar
            '3100'              | '3101'              | '3104'              | 'Infektion - Minimax vs. Tilfaeldig'
            '3100'              | '3103'              | '3102'              | 'Infektion - Tilfaeldig vs. Minimax'
            '3000'              | '3001'              | '3004'              | 'FirePaaStribe - Minimax vs. Tilfaeldig'
            '3000'              | '3003'              | '3002'              | 'FirePaaStribe - Tilfaeldig vs. Minimax'
            '3200'              | '3201'              | '3202'              | 'TraekEnVinder'
    }
}
