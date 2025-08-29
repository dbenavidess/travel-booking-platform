package com.example.travelbooking.controller;

import com.example.travelbooking.model.Flight;
import com.example.travelbooking.model.SearchCriteria;
import com.example.travelbooking.service.FlightService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;

@WebMvcTest(FlightController.class)
public class FlightControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FlightService flightService;

    @Test
    void testSearchFlightsEndpoint() throws Exception {
        Flight mockFlight = Flight.builder()
                .flightId("FL123")
                .airline("Delta")
                .origin("NYC")
                .destination("LON")
                .price(500.0)
                .currency("USD")
                .build();

        when(flightService.searchFlights(any(SearchCriteria.class)))
                .thenReturn(Collections.singletonList(mockFlight));

        mockMvc.perform(get("/api/flights/search")
                        .param("origin", "NYC")
                        .param("destination", "LON")
                        .param("startDate", LocalDate.now().plusDays(1).toString())
                        .param("endDate", LocalDate.now().plusDays(10).toString())
                        .param("passengers", "1")
                        .contentType(APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].airline").value("Delta"));
    }
}