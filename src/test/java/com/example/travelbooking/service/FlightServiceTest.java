package com.example.travelbooking.service;

import com.example.travelbooking.client.ExpediaApiClient;
import com.example.travelbooking.model.Flight;
import com.example.travelbooking.model.SearchCriteria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class FlightServiceTest {

    @Mock
    private ExpediaApiClient expediaApiClient;

    @InjectMocks
    private FlightService flightService;

    private SearchCriteria criteria;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        criteria = SearchCriteria.builder()
                .origin("NYC")
                .destination("LON")
                .startDate(LocalDate.now().plusDays(10))
                .endDate(LocalDate.now().plusDays(20))
                .passengers(2)
                .build();
    }

    @Test
    void testSearchFlightsReturnsFlights() {
        Flight mockFlight = Flight.builder()
                .flightId("FL123")
                .airline("Delta")
                .origin("NYC")
                .destination("LON")
                .price(500.0)
                .currency("USD")
                .build();

        when(expediaApiClient.searchFlights(criteria))
                .thenReturn(Collections.singletonList(mockFlight));

        List<Flight> flights = flightService.searchFlights(criteria);

        assertEquals(1, flights.size());
        assertEquals("Delta", flights.get(0).getAirline());
    }
}