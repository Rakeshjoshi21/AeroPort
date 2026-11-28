package com.skyguide.skyguide;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class FlightController {

    @Value("${aviationstack.key}")
    private String apiKey;

    @GetMapping("/flight/{number}")
    public ResponseEntity<?> getFlight(@PathVariable String number) {
        String flightNumber = number.replaceAll("\\s+", "").toUpperCase();

        URI url = UriComponentsBuilder
                .fromUriString("https://api.aviationstack.com/v1/flights")
                .queryParam("access_key", apiKey)
                .queryParam("flight_iata", flightNumber)
                .build()
                .encode()
                .toUri();

        try {
            Map response = new RestTemplate().getForObject(url, Map.class);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(502)
                    .body(Map.of("error", "Could not retrieve flight information."));
        }
    }
}