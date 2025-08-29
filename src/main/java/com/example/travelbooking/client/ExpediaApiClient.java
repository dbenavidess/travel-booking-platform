package com.example.travelbooking.client;

import com.example.travelbooking.model.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.HttpHeaders;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class ExpediaApiClient {

    @Value("${expedia.api.base-url}")
    private String baseUrl;

    @Value("${expedia.api.key}")
    private String apiKey;

    @Value("${expedia.api.secret}")
    private String apiSecret;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private String getAuthHeader() {
        String auth = apiKey + ":" + apiSecret;
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
        return "Basic " + encodedAuth;
    }

    public List<Flight> searchFlights(SearchCriteria criteria) {
        List<Flight> flights = new ArrayList<>();
        try (CloseableHttpClient client = HttpClients.createDefault()) {

            String url = String.format("%s/v4/air/offer-search?origin=%s&destination=%s&departureDate=%s&returnDate=%s&adults=%d",
                    baseUrl,
                    criteria.getOrigin(),
                    criteria.getDestination(),
                    criteria.getStartDate(),
                    criteria.getEndDate(),
                    criteria.getPassengers()
            );

            HttpGet request = new HttpGet(url);
            request.addHeader(HttpHeaders.AUTHORIZATION, getAuthHeader());
            request.addHeader(HttpHeaders.CONTENT_TYPE, "application/json");

            var response = client.execute(request);
            String json = EntityUtils.toString(response.getEntity());

            JsonNode root = objectMapper.readTree(json);
            // Parse JSON according to Expedia Rapid flights API
            // (You will adapt based on actual response schema)
            root.path("offers").forEach(offer -> {
                flights.add(
                        Flight.builder()
                                .flightId(offer.path("id").asText())
                                .airline(offer.path("airline").asText())
                                .origin(criteria.getOrigin())
                                .destination(criteria.getDestination())
                                .departureTime(java.time.LocalDateTime.parse(offer.path("departureTime").asText()))
                                .arrivalTime(java.time.LocalDateTime.parse(offer.path("arrivalTime").asText()))
                                .price(offer.path("price").asDouble())
                                .currency(offer.path("currency").asText())
                                .build()
                );
            });

        } catch (Exception e) {
            log.error("Expedia flight search failed", e);
            throw new ExpediaApiException("Error fetching flights from Expedia", e);
        }
        return flights;
    }

    public List<Hotel> searchHotels(SearchCriteria criteria) {
        // Similar approach: build GET request, parse response into Hotel objects
        return new ArrayList<>();
    }

    public List<RentalCar> searchCars(SearchCriteria criteria) {
        // Similar approach: call Cars API endpoint, map to RentalCar objects
        return new ArrayList<>();
    }
}